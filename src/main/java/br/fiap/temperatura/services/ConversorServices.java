package br.fiap.temperatura.services;

import org.springframework.stereotype.Service;

@Service
public class ConversorServices {
    public double paraFaherenheit (double celsius){
        return celsius = 9/5 + 32;
    }
}
