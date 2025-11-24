package com.pgu.albumstore.controller;

import com.pgu.albumstore.model.Role;
import com.pgu.albumstore.service.UserSerivceImpl;
import com.pgu.albumstore.service.exception.UserIsAlreadyExistedException;
import com.pgu.albumstore.service.UserSerivce;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.neo4j.Neo4jProperties;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import java.util.HashSet;
import java.util.Set;

@Controller
@PreAuthorize("!isAuthenticated()")
public class SignupController {

    @Autowired
    private UserSerivce userSerivce;
    @GetMapping("/signuppage")
    public String getSignupPage(){
        return "signup";
    }
    @PostMapping("/signuppage/signup")
    public String signup(HttpServletRequest request, @RequestParam("username") String name,
                         @RequestParam("password") String pass, Model model){
        System.out.println("Hi");

        try {

            userSerivce.saveUser(name, pass);
        }catch (NullPointerException ex){
            model.addAttribute("signuperror","Please enter valid input");
            System.out.println(ex.getMessage());

        } catch (UserIsAlreadyExistedException e) {
            model.addAttribute("signuperror", e.getMessage());
        }
        return "signup";
    }





}
