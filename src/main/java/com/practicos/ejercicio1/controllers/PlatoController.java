package com.practicos.ejercicio1.controllers;

import com.practicos.ejercicio1.models.Plato;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/platos")
public class PlatoController {

    private List<Plato> platos = new ArrayList<>();

    @GetMapping
    public List<Plato> obtenerPlatos(){
        return null;
    }

    @GetMapping("/{nroPlato}")
    public String obtenerPlatoPorNro(@PathVariable Long nroPlato){
        return null;
    }
}
