package com.example.demo.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@Tag(name = "Test", description = "Controlador para verificar el token")
public class TestController {

    /**
     * ✅ ENDPOINT PROTEGIDO (requiere JWT válido)
     *
     * - Aparece con 🔒 candado en Swagger.
     * - Si no se envía el token o es inválido → responde 401.
     */
    @Operation(
            summary = "Endpoint protegido. Requiere token JWT válido",
            description = "Solo accesible si el usuario envía un token válido en la cabecera Authorization.",
            security = @SecurityRequirement(name = "BearerAuth") // 👈 Esto muestra el candado
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Acceso permitido (token válido)",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(example = "{ \"message\": \"Acceso permitido, tienes un token válido\" }")
                    )
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Token inválido, expirado o no proporcionado",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(example = "{ \"error\": \"Token inválido o expirado\" }")
                    )
            )
    })
    @GetMapping("/hello")
    public ResponseEntity<?> hello() {
        return ResponseEntity.ok(Map.of("message", "Acceso permitido, tienes un token válido"));
    }
}