package com.Sayuru.MyWeb.controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.security.web.csrf.CsrfToken;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {


    @RequestMapping("/")
    public String greet(HttpServletRequest request ){
        System.out.println("Am here");
        return "Wellcome to SpringBoot "+ request.getSession().getId();
    }

    @RequestMapping("csrf-token")
    public CsrfToken getCsrfToken(HttpServletRequest request){
        return (CsrfToken) request.getAttribute("_csrf");
    }

    @RequestMapping("/about")
    public String about(){
        return "About us";
    }
}

