package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;
import org.springframework.stereotype.Controller;

@Controller
public class SpringBoot {
    
    @GetMapping("/hello")
    public String hello(Model model) {
        return "login";
    }
}