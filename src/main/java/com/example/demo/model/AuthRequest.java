package com.example.demo.model;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Modelo que representa las credenciales enviadas para autenticación.
 */
@Schema(description = "Modelo con las credenciales del usuario para iniciar sesión.")
public class AuthRequest {

    @Schema(description = "Nombre de usuario para autenticarse.", example = "admin")
    private String username;

    @Schema(description = "Contraseña del usuario.", example = "1234")
    private String password;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
