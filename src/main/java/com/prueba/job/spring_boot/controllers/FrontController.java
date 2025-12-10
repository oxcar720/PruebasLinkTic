package com.prueba.job.spring_boot.controllers;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontController {
    
    @GetMapping({"/", "/inicio", "/home"})
    public String index(){
        return "index";
    }
}
