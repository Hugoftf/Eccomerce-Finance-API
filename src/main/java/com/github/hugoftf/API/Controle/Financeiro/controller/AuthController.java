package com.github.hugoftf.API.Controle.Financeiro.controller;

import com.github.hugoftf.API.Controle.Financeiro.dto.AuthResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.LoginRequest;
import com.github.hugoftf.API.Controle.Financeiro.dto.UserDTO;
import com.github.hugoftf.API.Controle.Financeiro.dto.UserResponseDTO;
import com.github.hugoftf.API.Controle.Financeiro.service.JwtService;
import com.github.hugoftf.API.Controle.Financeiro.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService service;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthController(UserService service,
                          AuthenticationManager authenticationManager,
                          JwtService jwtService) {
        this.service = service;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponseDTO> register(@RequestBody @Valid UserDTO dto) {

        UserResponseDTO user = service.register(dto);



        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(@RequestBody LoginRequest dto) {

        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.email(),
                        dto.password()
                )
        );

        UserDetails user = (UserDetails) auth.getPrincipal();

        String token = jwtService.generateToken(user);

        return ResponseEntity.ok(new AuthResponseDTO(token, "Bearer"));
    }
}