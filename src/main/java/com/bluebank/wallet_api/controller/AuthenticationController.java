package com.bluebank.wallet_api.controller;

import com.bluebank.wallet_api.dto.AuthenticationDTO;
import com.bluebank.wallet_api.dto.LoginResponseDTO;
import com.bluebank.wallet_api.dto.UserDTO;
import com.bluebank.wallet_api.infra.security.TokenService;
import com.bluebank.wallet_api.model.User;
import com.bluebank.wallet_api.repository.UserRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("auth")
public class AuthenticationController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private UserRepository repository;

    @Autowired
    private TokenService tokenService;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO data){
        // Cria o token de autenticação interno do Spring
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.password());

        // O Manager vai até o banco validar a senha criptografada
        var auth = this.authenticationManager.authenticate(usernamePassword);

        // Se deu certo, gera o JWT para o usuário
        var token = tokenService.generateToken((User) auth.getPrincipal());

        return ResponseEntity.ok(new LoginResponseDTO(token));
    }

    @PostMapping("/register")
    public ResponseEntity register(@RequestBody @Valid UserDTO data){
        if(this.repository.findByEmail(data.email()) != null) return ResponseEntity.badRequest().build();


        String encryptedPassword = new BCryptPasswordEncoder().encode(data.password());

        User newUser = new User(data);
        newUser.setPassword(encryptedPassword); // Sobrescreve com a senha segura

        this.repository.save(newUser);

        return ResponseEntity.ok().build();
    }
}