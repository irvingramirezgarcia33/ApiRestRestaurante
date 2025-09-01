package com.mx.ApiRestRestaurante.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Mesa {
    @Id
    private Long id;

    @Column(nullable = false)
    private Integer numMesa;

    @Column(nullable = false)
    private Integer numSillas;

    @ManyToOne
    @JoinColumn(name = "id_mesero", nullable = false)
    private Mesero mesero;

    // Getters and Setters
}