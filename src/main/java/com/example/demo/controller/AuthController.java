package com.example.demo.controller;

import com.example.demo.model.AuthRequest;
import com.example.demo.security.JwtUtil;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@Tag(name = "Autenticación", description = "Endpoint para iniciar sesión y obtener token JWT")
public class AuthController {

    private final JwtUtil jwtUtil;

    public AuthController(JwtUtil jwtUtil) {
        this.jwtUtil = jwtUtil;
    }

    @Operation(
            summary = "Iniciar sesión",
            description = "Autentica al usuario y devuelve un token JWT si las credenciales son correctas."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "Autenticación exitosa.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(example = "{ \"token\": \"abc.def.ghi\" }"))
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Credenciales incorrectas.",
                    content = @Content(mediaType = "application/json",
                            schema = @Schema(example = "{ \"error\": \"Usuario o contraseña incorrectos\" }"))
            )
    })
    @PostMapping("/login")
    public ResponseEntity<?> login(
            @org.springframework.web.bind.annotation.RequestBody AuthRequest request) {

        if (request.getUsername().equals("admin") && request.getPassword().equals("1234")) {
            String token = jwtUtil.generateToken(request.getUsername());
            return ResponseEntity.ok(Map.of("token", token));
        }

        return ResponseEntity.status(401).body(Map.of("error", "Usuario o contraseña incorrectos"));
    }
}