package com.apimarket.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "apis")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Api {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String nombre;
    
    @Column(columnDefinition = "TEXT")
    private String descripcion;
    
    @Column(nullable = false)
    private String categoria;
    
    @Column(nullable = false)
    private Double precio;
    
    @Column(nullable = false)
    private String endpoint;
    
    @Column(name = "metodo_http", nullable = false)
    private String metodoHttp = "GET";
    
    @Column(name = "rate_limit", nullable = false)
    private Integer rateLimit = 1000;
    
    @Column(name = "documentacion_url")
    private String documentacionUrl;
    
    @Column(nullable = false)
    private Boolean activa = true;
    
    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion = LocalDateTime.now();
    
    @Column(name = "fecha_actualizacion")
    private LocalDateTime fechaActualizacion = LocalDateTime.now();
    
    @ManyToOne
    @JoinColumn(name = "creador_id", nullable = false)
    private Usuario creador;
    
    @OneToMany(mappedBy = "api", cascade = CascadeType.ALL)
    private List<Suscripcion> suscripciones = new ArrayList<>();
}