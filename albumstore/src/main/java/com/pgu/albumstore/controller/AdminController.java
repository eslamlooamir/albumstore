package com.pgu.albumstore.controller;

import com.pgu.albumstore.model.Album;
import com.pgu.albumstore.model.Genere;
import com.pgu.albumstore.model.Invoice;
import com.pgu.albumstore.model.Singer;
import com.pgu.albumstore.service.AlbumService;
import com.pgu.albumstore.service.SingerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;

@Controller
@PreAuthorize("hasRole('ROLE_ADMIN')")

public class AdminController {
    private static String UPLOADED_FOLDER = "";
    @Autowired
    private AlbumService albumService;

    @Autowired
    private SingerService singerService;
    @GetMapping("/admin/adminpage")
    public String getAdminPage(Model model){
        model.addAttribute("singers",singerService.getAllSingers());
        return "admin";

    }   @GetMapping("/admin/addsingerpage")
    public String getAdminPage(){
        return "addsinger";
    }

    @PostMapping("/admin/addsingertodb")
    public String addSingertoDb(Model model, @RequestParam("fname") String fname,
                                @RequestParam("lname") String lname,
                                @RequestParam("nickname")String nname){
singerService.addSinger(fname,lname,nname);
        return "addsinger";

    }
    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/addalbum")
    public String addAlbum(@RequestParam Long id, Model model) {

        model.addAttribute("categories", Genere.values());
        model.addAttribute("singer_id",  id);
        return "addalbum";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/visitalbum")
    public String getAlbumPage(@RequestParam Long id, Model model) {

        model.addAttribute("singer_id", id);

            Singer singer = singerService.getSingerById(Long.valueOf(id));
            Set<Album> albumList = singer.getAlbums();
            if (albumList.size() != 0) {
                model.addAttribute("albums", albumList);
            }

        return "visitalbum";
    }

    @RequestMapping(value = "/admin/addalbumtodb")
    public String AdminAddAlbum(@RequestParam("file") MultipartFile file,
                                @RequestParam String category, @RequestParam Long id, Model model, @RequestParam String albumname, @RequestParam double price, @RequestParam @DateTimeFormat(pattern="yyyy-MM-dd") Date albumdate) {
        if(price <=0) {
            model.addAttribute("error","Price is :"+price);
            return "error";
        }
        Album al = new Album();
        al.setAlbumname(albumname);
        al.setAlbumreleasedate(albumdate);

        al.setPrice(price);
        al.setSinger(singerService.getSingerById(id));

        al.setGenere(Genere.valueOf(category));

        try {
            byte[] bytes = file.getBytes();
            Path path = Paths.get(UPLOADED_FOLDER + file.getOriginalFilename());
            Path p = Files.write(path, bytes);
            al.setSample(p.toUri().getPath());
            albumService.saveAlbum(al);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return "redirect:/admin/adminpage";

    }
    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/bestalbums")
    public String bestAlbums( Model model,@RequestParam String category) {
        List<Album> la=albumService.getAllAlbum();
        List<Album> sendList=new ArrayList<>();
        for(Album al: la) {
            if(al.getGenere().name().equalsIgnoreCase(category)) {
                sendList
                        .add(al);
            }

        }
        Comparator<Album> compareByInvoiceSize = new Comparator<Album>() {
            @Override
            public int compare(Album o1, Album o2) {
                return  o2.getCounter()-o1.getCounter();
            }
        };

        Collections.sort(sendList,compareByInvoiceSize);
        for(Album al: sendList) {
            int i = 0;
            for(Invoice in: al.getInvoices()){
                i+=in.getNumber();
            }
            al.setNumber(i);

        }

        model.addAttribute("albums",sendList);
        return "bestsellingalbum";
    }

    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/bestvote")
    public String bestVote( Model model,@RequestParam String category) {
        List<Album> la=albumService.getAllAlbum();
        List<Album> sendList=new ArrayList<>();
        for(Album al: la) {
            if(al.getGenere().name().equalsIgnoreCase(category)) {
                sendList.add(al);
            }

        }
        Comparator<Album> compareByInvoiceSize = new Comparator<Album>() {
            @Override
            public int compare(Album o1, Album o2) {
                return  o2.getVotes().size()-o1.getVotes().size();
            }
        };
        Collections.sort(sendList,compareByInvoiceSize);


        model.addAttribute("albums",sendList);
        return "bestalbumbyvote";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/topvote")
    public String getTopVotePage(Model model) {

        model.addAttribute("generes", Genere.values());

        return "topvote";
    }
    @PreAuthorize("hasRole('ADMIN')")
    @RequestMapping(value = "/admin/categorylist")
    public String getCategoryPage(Model model) {

        model.addAttribute("categories", Genere.values());

        return "topcategory";
    }

}
