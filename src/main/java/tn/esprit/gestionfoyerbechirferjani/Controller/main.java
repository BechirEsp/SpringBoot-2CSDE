package tn.esprit.gestionfoyerbechirferjani.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class main {
    @GetMapping
    public String hello() {
        return "Hello World";
    }
}
