package com.apimarket.security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RegistroRequest {
    private String email;
    private String password;
    private String nombre;
    private String apellido;
    private String rol;
}