package com.apimarket;

import com.apimarket.model.Api;
import com.apimarket.model.Usuario;
import com.apimarket.repository.ApiRepository;
import com.apimarket.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@Configuration
public class DataInitializer {
    
    @Bean
    CommandLineRunner initDatabase(UsuarioRepository usuarioRepository, 
                                   ApiRepository apiRepository,
                                   PasswordEncoder passwordEncoder) {
        return args -> {
            // Crear usuario admin si no existe
            if (usuarioRepository.findByEmail("admin@apimarket.com").isEmpty()) {
                Usuario admin = new Usuario();
                admin.setEmail("admin@apimarket.com");
                admin.setPassword(passwordEncoder.encode("admin123"));
                admin.setNombre("Admin");
                admin.setApellido("Sistema");
                admin.setRol(Usuario.Rol.ADMIN);
                admin.setSaldo(1000.0);
                usuarioRepository.save(admin);
                
                // Crear algunas APIs de ejemplo
                Api api1 = new Api();
                api1.setNombre("API del Clima");
                api1.setDescripcion("API para obtener información meteorológica actual");
                api1.setCategoria("Clima");
                api1.setPrecio(50.0);
                api1.setEndpoint("/api/clima/actual");
                api1.setMetodoHttp("GET");
                api1.setRateLimit(1000);
                api1.setDocumentacionUrl("https://docs.climaapi.com");
                api1.setCreador(admin);
                apiRepository.save(api1);
                
                Api api2 = new Api();
                api2.setNombre("API de Conversión de Moneda");
                api2.setDescripcion("API para convertir entre diferentes monedas");
                api2.setCategoria("Finanzas");
                api2.setPrecio(75.0);
                api2.setEndpoint("/api/moneda/convertir");
                api2.setMetodoHttp("POST");
                api2.setRateLimit(500);
                api2.setDocumentacionUrl("https://docs.currencyapi.com");
                api2.setCreador(admin);
                apiRepository.save(api2);
                
                System.out.println("=== DATOS INICIALES CREADOS ===");
                System.out.println("Usuario: admin@apimarket.com / admin123");
                System.out.println("APIs creadas: 2");
            }
        };
    }
}