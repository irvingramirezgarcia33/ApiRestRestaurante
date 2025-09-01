package com.mx.ApiRestRestaurante.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Column;
import java.math.BigDecimal;

@Entity
public class Mesero {
    @Id
    private Long id;

    @Column(nullable = false, length = 70)
    private String nombre;

    @Column(nullable = false, length = 70)
    private String app;

    @Column(length = 70)
    private String apm;

    @Column(nullable = false)
    private BigDecimal sueldo;

    // getters y setters...
}