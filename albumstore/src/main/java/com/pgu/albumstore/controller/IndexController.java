package com.pgu.albumstore.controller;


import com.pgu.albumstore.service.AlbumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class IndexController {

    @Autowired
private AlbumService albumService;

    @RequestMapping("/")
    public String getIndexPage(Model model){
        model.addAttribute("albums",albumService.getAllAlbum());
        return "index";
    }

}
