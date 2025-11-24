package com.pgu.albumstore.controller;

import com.pgu.albumstore.model.Album;
import com.pgu.albumstore.model.User;
import com.pgu.albumstore.model.Vote;
import com.pgu.albumstore.service.AlbumService;
import com.pgu.albumstore.service.VoteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Date;
import com.pgu.albumstore.service.UserSerivce;
@Controller
@PreAuthorize("hasRole('USER')")
public class VoteController {
    @Autowired
  private  AlbumService albumService;
    @Autowired
   private UserSerivce userService;
    @Autowired
   private VoteService voteService;

    @RequestMapping("/vote")
    public String getVotePage(Model model) {
        model.addAttribute("albums",albumService.getAllAlbum());

        return "votealbum";
    }
    @RequestMapping("/votesavetodb")
    public String addVoteToDb(Model model, @RequestParam String username, @RequestParam Long albumid) {
        User user= userService.findUserByUsername(username);
        Date uservdate= user.getLastvotedate();
        Date date = new Date();

        if(uservdate==null || minusOldDateWithNow(date)>30) {

            //SimpleDateFormat formatter= new SimpleDateFormat("yyyy-MM-dd");

            user.setLastvotedate(date);
            Album album=albumService.getAlbumById(albumid);
            Vote vote = new Vote();

            vote.setUser(user);
            vote.setVoteDate(date);
            vote.setAlbum(album);
            userService.updateUser(user);
            Vote t = voteService.saveVote(vote);
        } else {
            model.addAttribute("error","Only monthly");
            return "error";
        }
        return "redirect:/";
    }
    public long minusOldDateWithNow(Date old) {
        Date now = new Date(System.currentTimeMillis());
        long diff = old.getTime() - now.getTime();

        long diffDays = diff / (24 * 60 * 60 * 1000);
        return diffDays;
    }
}
