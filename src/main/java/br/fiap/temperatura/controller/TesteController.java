package br.fiap.temperatura.controller;

import br.fiap.temperatura.services.ConversorServices;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller

public class TesteController {
    private final ConversorServices service;

    public TesteController (ConversorServices service){
        this.service = service;
    }
    @PostMapping("/msg")
    public String msg(@RequestParam double temperatura, Model model){
        model.addAttribute("temperatura",temperatura = (temperatura*9/5)+32);
                return "index";
    }

}
