package com.emanuel.devocional.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import com.emanuel.devocional.model.Devocional;;

@RestController
public class HelloController {

    @GetMapping("/")
    public Devocional Hello() {
        return new Devocional("Confie no senhor", "Salmo 23:01",
                "mesmo nos momentos dificeis o senhor nos ajudara e ele é o nosso senhor ", "107 da Harpa",
                "salmos 23, proverbios 3, genesis 12");
    }

}