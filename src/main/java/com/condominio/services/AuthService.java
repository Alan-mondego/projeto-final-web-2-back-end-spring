package com.condominio.services;

import com.condominio.dto.LoginDTO;
import com.condominio.dto.TokenDTO;
import org.springframework.security.core.userdetails.UserDetailsService;

public interface AuthService extends UserDetailsService {
    TokenDTO login(LoginDTO dados);


    void solicitarRecuperacaoSenha(String email);
    void redefinirSenha(String token, String novaSenha);
}