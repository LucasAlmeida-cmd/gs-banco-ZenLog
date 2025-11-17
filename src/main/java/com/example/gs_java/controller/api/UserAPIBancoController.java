package com.example.gs_java.controller.api;

import com.example.gs_java.model.Administrador;
import com.example.gs_java.model.Usuario;
import com.example.gs_java.service.AdministradorService;
import com.example.gs_java.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/apiBanco/")
@RequiredArgsConstructor
public class UserAPIBancoController {

    @Autowired
    private UsuarioService usuarioService;
    @Autowired
    private AdministradorService administradorService;

    @PostMapping("/registrarUsuario")
    public ResponseEntity<String> registrarUsuario(@Valid @RequestBody Usuario dto) {
        usuarioService.criarNovoUsuarioBanco(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Usuário registrado com sucesso!");
    }


    @PostMapping("/registrarAdmin")
    public ResponseEntity<String> registrarAdmin(@Valid @RequestBody Administrador dto) {
        administradorService.criarNovoAdminBanco(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body("Admin registrado com sucesso!");
    }
}
