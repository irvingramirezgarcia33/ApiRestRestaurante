package com.mx.ApiRestRestaurante.Repository;

import com.mx.ApiRestRestaurante.entity.Mesa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MesaRepository extends JpaRepository<Mesa, Long> {
    boolean existsByNumMesa(Integer numMesa);
}