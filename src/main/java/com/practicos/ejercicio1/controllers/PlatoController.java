package com.practicos.ejercicio1.controllers;

import com.practicos.ejercicio1.models.Plato;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/platos")
public class PlatoController {

    private List<Plato> platos = new ArrayList<>();

    @GetMapping
    public List<Plato> obtenerPlatos(){
        return platos;
    }

    @GetMapping("/{nroPlato}")
    public Plato obtenerPlatoPorNro(@PathVariable Long nroPlato) {
        for (Plato p : platos) {
            if (p.getNroPlato().equals(nroPlato)) {
                return p;
            }
        }
        return null;
    }

    @PostMapping
    public Plato agregarPlato(@RequestBody Plato plato){
        platos.add(plato);
        return plato;
    }
}
