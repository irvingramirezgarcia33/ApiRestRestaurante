package com.mx.ApiRestRestaurante.service;

import com.mx.ApiRestRestaurante.entity.Mesero;
import com.mx.ApiRestRestaurante.repository.MeseroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MeseroService {
    @Autowired
    private MeseroRepository meseroRepository;

    public List<Mesero> listar() {
        return meseroRepository.findAll();
    }

    public Mesero guardar(Mesero mesero) throws Exception {
        if (meseroRepository.existsById(mesero.getId())) {
            throw new Exception("El ID ya existe");
        }
        if (meseroRepository.existsByNombreAndAppAndApm(mesero.getNombre(), mesero.getApp(), mesero.getApm())) {
            throw new Exception("El nombre completo ya existe");
        }
        return meseroRepository.save(mesero);
    }

    public Optional<Mesero> buscarPorId(Long id) {
        return meseroRepository.findById(id);
    }

    public Mesero editar(Mesero mesero) throws Exception {
        if (!meseroRepository.existsById(mesero.getId())) {
            throw new Exception("El ID no existe");
        }
        return meseroRepository.save(mesero);
    }

    public void eliminar(Long id) throws Exception {
        if (!meseroRepository.existsById(id)) {
            throw new Exception("El ID no existe");
        }
        meseroRepository.deleteById(id);
    }
}