package com.condominio.services;

public interface EmailService {


    void notificarSolicitacaoAcesso(String nome, String email, Long idUsuario);

    void notificarAprovacao(String email);
    void enviarEmailRecuperacao(String email, String token);
}