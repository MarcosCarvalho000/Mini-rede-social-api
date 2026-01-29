package dev.rede_social.services;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import dev.rede_social.DTOs.auth.AuthDTO;
import dev.rede_social.DTOs.auth.CadastroDTO;
import dev.rede_social.DTOs.auth.LoginResponseDTO;
import dev.rede_social.models.User.Usuario;
import dev.rede_social.repository.UsuarioRepository;
import dev.rede_social.security.TokenService;

@Service
public class LoginService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private TokenService tokenService;

    @Autowired
    AuthenticationManager authenticationManager;

    public ResponseEntity<?> login(AuthDTO body) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(body.email(), body.password());
        var auth = this.authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((Usuario) auth.getPrincipal());
        
        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    public ResponseEntity<?> cadastro(CadastroDTO body) {
        if (this.usuarioRepository.findByEmail(body.email()) != null) return ResponseEntity.badRequest().build();
        if (this.usuarioRepository.findByNameuser(body.username()) != null) return ResponseEntity.badRequest().build();
        
        if (!body.name().isEmpty() && !body.username().isEmpty() && !body.email().isEmpty() && !body.password().isEmpty()) {
            String encryptedPassword = new BCryptPasswordEncoder().encode(body.password());
            Usuario newUsuario = new Usuario(body.name(), body.username(), body.email(), encryptedPassword);
    
            this.usuarioRepository.save(newUsuario);

            var usernamePassword = new UsernamePasswordAuthenticationToken(body.email(), body.password());
            var auth = this.authenticationManager.authenticate(usernamePassword);

            var token = tokenService.generateToken((Usuario) auth.getPrincipal());
            
            return ResponseEntity.ok(new LoginResponseDTO(token));
        } else return ResponseEntity.badRequest().build();
    }
}
