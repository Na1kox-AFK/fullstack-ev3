package com.apimarket.repository;

import com.apimarket.model.Api;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApiRepository extends JpaRepository<Api, Long> {
    List<Api> findByActivaTrue();
    List<Api> findByCategoria(String categoria);
    List<Api> findByCreadorId(Long creadorId);
    List<Api> findByPrecioBetween(Double minPrecio, Double maxPrecio);
}