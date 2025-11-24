package com.pgu.albumstore.controller;


import org.springframework.beans.factory.annotation.Value;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

public class AboutusController {
    @Value("${app.creator}")
    private String appCreator;
    @Value("${app.professor}")
    private String professor;
    @Value("${app.university}")
    private String university;

    @GetMapping("/aboutus")

    public String getAboutUsPage(Model model){
        model.addAttribute("appcreator",appCreator);
        model.addAttribute("appuniversity",university);
        model.addAttribute("appprofessor",professor);
        return "aboutus";
    }


}
