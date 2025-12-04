package com.apimarket.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "suscripciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Suscripcion {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "api_key", unique = true)
    private String apiKey;
    
    @Column(nullable = false)
    private Boolean activa = true;
    
    @Column(name = "fecha_inicio", nullable = false)
    private LocalDateTime fechaInicio = LocalDateTime.now();
    
    @Column(name = "fecha_fin")
    private LocalDateTime fechaFin;
    
    @Column(name = "requests_consumidos")
    private Integer requestsConsumidos = 0;
    
    @Column(name = "requests_totales", nullable = false)
    private Integer requestsTotales;
    
    @ManyToOne
    @JoinColumn(name = "usuario_id", nullable = false)
    private Usuario usuario;
    
    @ManyToOne
    @JoinColumn(name = "api_id", nullable = false)
    private Api api;
    
    @PrePersist
    public void generarApiKey() {
        if (this.apiKey == null) {
            this.apiKey = "apk_" + java.util.UUID.randomUUID().toString().replace("-", "");
        }
        if (this.requestsTotales == null && this.api != null) {
            this.requestsTotales = this.api.getRateLimit();
        }
    }
}