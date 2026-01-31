package com.condominio.services;

import com.condominio.dto.AuthenticationDTO;
import com.condominio.dto.TokenDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {
    TokenDTO login(AuthenticationDTO dados);


    void solicitarRecuperacaoSenha(String email);
    void redefinirSenha(String token, String novaSenha);
}