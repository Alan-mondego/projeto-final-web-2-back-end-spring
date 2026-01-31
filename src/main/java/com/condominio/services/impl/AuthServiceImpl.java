package com.condominio.services.impl;

import com.condominio.config.TokenService;
import com.condominio.dto.LoginDTO;
import com.condominio.dto.TokenDTO;
import com.condominio.models.Role;
import com.condominio.models.StatusUsuario;
import com.condominio.models.Usuario;
import com.condominio.models.repository.MoradorRepository;
import com.condominio.models.repository.SindicoRepository;
import com.condominio.models.repository.UsuarioRepository;
import com.condominio.services.AuthService;
import com.condominio.services.EmailService; // <--- Importante
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime; // <--- Importante
import java.util.UUID; // <--- Importante

@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;
    @Autowired
    private MoradorRepository moradorRepository;
    @Autowired
    private SindicoRepository sindicoRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @Autowired
    private TokenService tokenService;

    @Autowired
    private EmailService emailService;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        return usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + email));
    }

    @Override
    public TokenDTO login(LoginDTO dados) {
        Usuario usuario = usuarioRepository.findByEmail(dados.email())
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));

        if (!passwordEncoder.matches(dados.senha(), usuario.getSenha())) {
            throw new RuntimeException("Senha incorreta");
        }
        if (usuario.getStatus() == StatusUsuario.AGUARDANDO_APROVACAO) {
            throw new RuntimeException("Cadastro pendente de aprovação.");
        }
        if (usuario.getStatus() == StatusUsuario.BLOQUEADO) {
            throw new RuntimeException("Conta bloqueada pelo administrador.");
        }

        String token = tokenService.generateToken(usuario);
        String nome = "Usuário";

        if (usuario.getRole() == Role.MORADOR) {
            nome = moradorRepository.findByUsuario(usuario).map(m -> m.getNome()).orElse(usuario.getEmail());
        } else if (usuario.getRole() == Role.SINDICO) {
            nome = sindicoRepository.findByUsuario(usuario).map(s -> s.getNome()).orElse("Síndico");
        }

        return new TokenDTO(token, usuario.getId(), nome, usuario.getRole().toString());
    }

    // --- Implementação da Recuperação de Senha ---

    @Override
    public void solicitarRecuperacaoSenha(String email) {
        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("E-mail não encontrado no sistema."));

        String token = UUID.randomUUID().toString();

        // Token válido por 30 minutos
        usuario.setResetToken(token);
        usuario.setTokenExpiracao(LocalDateTime.now().plusMinutes(30));
        usuarioRepository.save(usuario);

        // Envia o e-mail (certifique-se que o EmailService tem esse método)
        emailService.enviarEmailRecuperacao(email, token);
    }

    @Override
    public void redefinirSenha(String token, String novaSenha) {
        Usuario usuario = usuarioRepository.findByResetToken(token)
                .orElseThrow(() -> new RuntimeException("Token inválido ou não encontrado."));

        if (usuario.getTokenExpiracao().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("O link de recuperação expirou. Solicite um novo.");
        }

        usuario.setSenha(passwordEncoder.encode(novaSenha));
        usuario.setResetToken(null);
        usuario.setTokenExpiracao(null);

        usuarioRepository.save(usuario);
    }
}