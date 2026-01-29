package dev.rede_social.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.DTOs.auth.AuthDTO;
import dev.rede_social.DTOs.auth.CadastroDTO;
import dev.rede_social.services.LoginService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    public LoginService loginService;

    

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDTO body) {
        return loginService.login(body);
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> Cadastro(@RequestBody CadastroDTO body) {
        return loginService.cadastro(body);
    }
}
