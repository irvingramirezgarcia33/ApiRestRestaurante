package com.mx.ApiRestRestaurante.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.mx.ApiRestRestaurante.entity.Mesero;
import com.mx.ApiRestRestaurante.repository.MeseroRepository;

@RestController
@RequestMapping("/api/meseros")
public class MeseroController {

    @Autowired
    private MeseroRepository meseroRepository;

    // Listar todos
    @GetMapping
    public List<Mesero> listar() {
        return meseroRepository.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public Mesero buscar(@PathVariable Long id) {
        return meseroRepository.findById(id).orElse(null);
    }

    // Guardar (INSERT)
    @PostMapping
    public Mesero guardar(@RequestBody Mesero mesero) {
        return meseroRepository.save(mesero);
    }

    // Actualizar
    @PutMapping("/{id}")
    public Mesero actualizar(@PathVariable Long id, @RequestBody Mesero mesero) {
        mesero.setId(id); // asegura que se actualice el existente
        return meseroRepository.save(mesero);
    }

    // Eliminar
    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        meseroRepository.deleteById(id);
    }
}