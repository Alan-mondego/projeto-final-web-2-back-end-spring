package com.condominio.services.impl;

import com.condominio.services.EmailService;
import com.sendgrid.Method;
import com.sendgrid.Request;
import com.sendgrid.Response;
import com.sendgrid.SendGrid;
import com.sendgrid.helpers.mail.Mail;
import com.sendgrid.helpers.mail.objects.Content;
import com.sendgrid.helpers.mail.objects.Email;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private SendGrid sendGrid;

    @Value("${condominio.mail.remetente}")
    private String remetenteEmail;

    @Value("${condominio.mail.admin}")
    private String adminEmail;


    @Override
    public void notificarSolicitacaoAcesso(String nome, String emailSolicitante, String token) {
        String assunto = "Nova Solicitação de Acesso: " + nome;


        String linkAprovacao = "http://localhost:8081/sindicos/aprovar?token=" + token;

        String mensagem = String.format(
                "O usuário %s (%s) solicitou cadastro como SÍNDICO.\n\n" +
                        "Para aprovar, clique aqui: %s",
                nome, emailSolicitante, linkAprovacao
        );

        enviarEmail(adminEmail, assunto, mensagem);
    }

    @Override
    public void notificarAprovacao(String emailDestinatario) {
        String assunto = "Cadastro Aprovado!";
        String mensagem = "Seu cadastro foi aprovado. Você já pode acessar o sistema.";

        enviarEmail(emailDestinatario, assunto, mensagem);
    }

    private void enviarEmail(String para, String assunto, String texto) {
        Email de = new Email(remetenteEmail);
        Email destinatario = new Email(para);
        Content conteudo = new Content("text/plain", texto);
        Mail mail = new Mail(de, assunto, destinatario, conteudo);

        Request request = new Request();
        try {
            request.setMethod(Method.POST);
            request.setEndpoint("mail/send");
            request.setBody(mail.build());

            Response response = sendGrid.api(request);

            if (response.getStatusCode() >= 200 && response.getStatusCode() < 300) {
                System.out.println(">> Email enviado via SendGrid para: " + para);
            } else {
                System.err.println(">> Erro SendGrid: " + response.getBody());
            }
        } catch (IOException ex) {
            System.err.println(">> Erro de conexão ao enviar email: " + ex.getMessage());
        }
    }

    @Override
    public void enviarEmailRecuperacao(String emailDestino, String token) {

        String link = "http://localhost:3000/redefinir-senha?token=" + token;

        String assunto = "Recuperação de Senha";
        String mensagem = "Você solicitou a troca de senha.\n\n" +
                "Clique no link abaixo para criar uma nova senha (válido por 30 min):\n" +
                link;

        enviarEmail(emailDestino, assunto, mensagem);
    }
}