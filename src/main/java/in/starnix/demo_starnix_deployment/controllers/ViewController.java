package in.starnix.demo_starnix_deployment.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ViewController {
    @GetMapping
    public String home() {
        return "home";
    }
}
