package com.mx.ApiRestRestaurante.Repository;

import com.mx.ApiRestRestaurante.entity.Mesero;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface MeseroRepository extends JpaRepository<Mesero, Long> {
    boolean existsByNombreAndAppAndApm(String nombre, String app, String apm);
    Optional<Mesero> findByNombreAndAppAndApm(String nombre, String app, String apm);
}