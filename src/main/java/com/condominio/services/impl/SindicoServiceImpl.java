package com.condominio.services.impl;

import com.condominio.models.Role;
import com.condominio.models.Sindico;
import com.condominio.models.StatusUsuario;
import com.condominio.models.Usuario;
import com.condominio.models.repository.SindicoRepository;
import com.condominio.models.repository.UsuarioRepository;
import com.condominio.services.EmailService;
import com.condominio.services.SindicoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SindicoServiceImpl implements SindicoService {

    @Autowired
    private SindicoRepository sindicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private EmailService emailService;

    @Override
    @Transactional
    public Sindico salvar(Sindico sindico) {
        if (sindico.getUsuario() == null) {
            throw new RuntimeException("Usuário (login/senha) é obrigatório para cadastrar síndico.");
        }

        Usuario usuario = sindico.getUsuario();

        if (usuarioRepository.findByEmail(usuario.getEmail()).isPresent()) {
            throw new RuntimeException("Erro: O e-mail " + usuario.getEmail() + " já está cadastrado no sistema.");
        }


        usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        usuario.setRole(Role.SINDICO);
        usuario.setStatus(StatusUsuario.AGUARDANDO_APROVACAO);

        Sindico salvo = sindicoRepository.save(sindico);

        try {
            emailService.notificarSolicitacaoAcesso(
                    salvo.getNome(),
                    usuario.getEmail(),
                    usuario.getId()
            );
        } catch (Exception e) {
            System.err.println("Erro ao enviar e-mail: " + e.getMessage());
        }

        return salvo;
    }


    @Override
    public List<Sindico> listarTodos() {
        return sindicoRepository.findAll();
    }

    @Override
    public Sindico buscarPorId(Long id) {
        return sindicoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Síndico não encontrado. ID: " + id));
    }

    @Override
    @Transactional
    public Sindico atualizar(Long id, Sindico sindicoAtualizado) {
        Sindico sindicoExistente = buscarPorId(id);

        sindicoExistente.setNome(sindicoAtualizado.getNome());
        sindicoExistente.setTelefone(sindicoAtualizado.getTelefone());
        sindicoExistente.setDataFim(sindicoAtualizado.getDataFim());
        sindicoExistente.setAtivo(sindicoAtualizado.getAtivo());

        return sindicoRepository.save(sindicoExistente);
    }

    @Override
    public void deletar(Long id) {
        if (!sindicoRepository.existsById(id)) {
            throw new RuntimeException("Síndico não encontrado.");
        }
        sindicoRepository.deleteById(id);
    }

    @Override
    public void aprovarCadastro(Long idUsuario) {
        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado para aprovação"));

        usuario.setStatus(StatusUsuario.ATIVO);
        usuarioRepository.save(usuario);

        emailService.notificarAprovacao(usuario.getEmail());
    }
}