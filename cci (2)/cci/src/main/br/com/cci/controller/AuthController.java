package br.com.cci.controller;

import br.com.cci.model.Usuario;
import br.com.cci.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    // Classe interna para mapear o JSON de entrada
    static class LoginRequest {
        public String email;
        public String senha;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            // Chama o Service que autentica (MySQL) e loga (MongoDB)
            Usuario usuarioLogado = authService.login(request.email, request.senha);

            // Retorna o objeto Usuario (sem senha)
            return ResponseEntity.ok(usuarioLogado);

        } catch (Exception e) {
            // Retorna 401 Unauthorized
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", e.getMessage()));
        }
    }
}