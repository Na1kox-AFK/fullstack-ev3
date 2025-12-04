package com.apimarket.repository;

import com.apimarket.model.Suscripcion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SuscripcionRepository extends JpaRepository<Suscripcion, Long> {
    List<Suscripcion> findByUsuarioId(Long usuarioId);
    Optional<Suscripcion> findByApiKey(String apiKey);
    Optional<Suscripcion> findByUsuarioIdAndApiId(Long usuarioId, Long apiId);
    List<Suscripcion> findByActivaTrue();
}