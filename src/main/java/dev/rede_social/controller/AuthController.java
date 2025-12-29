package dev.rede_social.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import dev.rede_social.models.User.Usuario;
import dev.rede_social.DTOs.auth.AuthDTO;
import dev.rede_social.DTOs.auth.CadastroDTO;
import dev.rede_social.DTOs.auth.LoginResponseDTO;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UsuarioRepository repository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager authenticationManager;

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthDTO body) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(body.email(), body.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((Usuario) auth.getPrincipal());
        
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/cadastro")
    public ResponseEntity<?> Cadastro(@RequestBody CadastroDTO body) {
        if (this.repository.findByEmail(body.email()) != null) return ResponseEntity.badRequest().build();
        if (this.repository.findByNameuser(body.username()) != null) return ResponseEntity.badRequest().build();
        
        if (!body.name().isEmpty() && !body.username().isEmpty() && !body.email().isEmpty() && !body.password().isEmpty()) {
            String encryptedPassword = new BCryptPasswordEncoder().encode(body.password());
            Usuario newUsuario = new Usuario(body.name(), body.username(), body.email(), encryptedPassword);
    
            this.repository.save(newUsuario);

            var usernamePassword = new UsernamePasswordAuthenticationToken(body.email(), body.password());
            var auth = this.authenticationManager.authenticate(usernamePassword);

            var token = tokenService.generateToken((Usuario) auth.getPrincipal());
            
            return ResponseEntity.ok(new LoginResponseDTO(token));
        } else return ResponseEntity.badRequest().build();
    }
}
