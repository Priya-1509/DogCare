package com.dogss.pro.Controller;


import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "register"; // this means it will load src/main/resources/templates/index.html
    }
    
}
