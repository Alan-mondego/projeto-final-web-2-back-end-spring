package com.condominio.services;

public interface EmailService {


    void notificarSolicitacaoAcesso(String nome, String email, String token);

    void notificarAprovacao(String email);
    void enviarEmailRecuperacao(String email, String token);
}