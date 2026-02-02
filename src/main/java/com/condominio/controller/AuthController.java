package com.condominio.controller;

import com.condominio.dto.AuthenticationDTO;
import com.condominio.dto.EsqueciSenhaDTO;
import com.condominio.dto.LoginResponseDTO;
import com.condominio.models.Role;
import com.condominio.models.Usuario;
import com.condominio.models.repository.MoradorRepository;
import com.condominio.config.TokenService;
import com.condominio.models.repository.SindicoRepository;
import com.condominio.services.AuthService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private MoradorRepository moradorRepository;

    @Autowired
    private AuthService authService;

    @Autowired
    private SindicoRepository sindicoRepository;

    @PostMapping("/login")
    public ResponseEntity login(@RequestBody @Valid AuthenticationDTO data) {
        var usernamePassword = new UsernamePasswordAuthenticationToken(data.email(), data.senha());
        var auth = authenticationManager.authenticate(usernamePassword);

        var token = tokenService.generateToken((Usuario) auth.getPrincipal());
        Usuario usuario = (Usuario) auth.getPrincipal();

        Long idParaRetornar = usuario.getId();
        String nome = usuario.getEmail();

        if (usuario.getRole() == Role.MORADOR) {
            var moradorOpt = moradorRepository.findByUsuario(usuario);
            if (moradorOpt.isPresent()) {
                idParaRetornar = moradorOpt.get().getId();
                nome = moradorOpt.get().getNome();
            }
        }else if (usuario.getRole()== Role.SINDICO){
            var sindicoOpt = sindicoRepository.findByUsuario(usuario);
            if(sindicoOpt.isPresent()){
                idParaRetornar = sindicoOpt.get().getId();
                nome = sindicoOpt.get().getNome();
            }
        }


        return ResponseEntity.ok(new LoginResponseDTO(
                token,
                idParaRetornar,
                nome,

                usuario.getRole()
        ));
    }
    
    @PostMapping("/esqueci-senha")
    public ResponseEntity<Void> esqueciSenha(@RequestBody @Valid EsqueciSenhaDTO dto) {

        authService.solicitarRecuperacaoSenha(dto.email());
        return ResponseEntity.ok().build();
    }

    @PostMapping("/redefinir-senha")
    public ResponseEntity<Void> redefinirSenha(@RequestBody Map<String, String> payload) {

        authService.redefinirSenha(payload.get("token"), payload.get("senha"));
        return ResponseEntity.ok().build();
    }
}