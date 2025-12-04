package com.apimarket.controller;

import com.apimarket.model.Api;
import com.apimarket.model.Usuario;
import com.apimarket.repository.ApiRepository;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/apis")
@RequiredArgsConstructor
@Tag(name = "APIs", description = "Gestión de APIs")
@SecurityRequirement(name = "bearerAuth")
public class ApiController {
    
    private final ApiRepository apiRepository;
    
    @GetMapping
    @Operation(summary = "Obtener todas las APIs activas")
    public ResponseEntity<List<Api>> obtenerTodasApis() {
        return ResponseEntity.ok(apiRepository.findByActivaTrue());
    }
    
    @GetMapping("/public")
    @Operation(summary = "Obtener APIs públicas")
    public ResponseEntity<List<Api>> obtenerApisPublicas() {
        return ResponseEntity.ok(apiRepository.findByActivaTrue());
    }
    
    @GetMapping("/categoria/{categoria}")
    @Operation(summary = "Obtener APIs por categoría")
    public ResponseEntity<List<Api>> obtenerPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(apiRepository.findByCategoria(categoria));
    }
    
    @PostMapping
    @Operation(summary = "Crear nueva API")
    public ResponseEntity<Api> crearApi(@RequestBody Api api, @AuthenticationPrincipal Usuario creador) {
        api.setCreador(creador);
        return ResponseEntity.ok(apiRepository.save(api));
    }
    
    @GetMapping("/mis-apis")
    @Operation(summary = "Obtener mis APIs")
    public ResponseEntity<List<Api>> obtenerMisApis(@AuthenticationPrincipal Usuario creador) {
        return ResponseEntity.ok(apiRepository.findByCreadorId(creador.getId()));
    }
    
    @GetMapping("/{id}")
    @Operation(summary = "Obtener API por ID")
    public ResponseEntity<Api> obtenerApiPorId(@PathVariable Long id) {
        return ResponseEntity.ok(apiRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("API no encontrada")));
    }
    
    @PutMapping("/{id}")
    @Operation(summary = "Actualizar API")
    public ResponseEntity<Api> actualizarApi(@PathVariable Long id, @RequestBody Api apiActualizada) {
        Api api = apiRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("API no encontrada"));
        
        api.setNombre(apiActualizada.getNombre());
        api.setDescripcion(apiActualizada.getDescripcion());
        api.setCategoria(apiActualizada.getCategoria());
        api.setPrecio(apiActualizada.getPrecio());
        api.setEndpoint(apiActualizada.getEndpoint());
        api.setMetodoHttp(apiActualizada.getMetodoHttp());
        api.setRateLimit(apiActualizada.getRateLimit());
        api.setDocumentacionUrl(apiActualizada.getDocumentacionUrl());
        
        return ResponseEntity.ok(apiRepository.save(api));
    }
    
    @DeleteMapping("/{id}")
    @Operation(summary = "Desactivar API")
    public ResponseEntity<Void> desactivarApi(@PathVariable Long id) {
        Api api = apiRepository.findById(id).orElseThrow(() -> 
            new RuntimeException("API no encontrada"));
        api.setActiva(false);
        apiRepository.save(api);
        return ResponseEntity.ok().build();
    }
}