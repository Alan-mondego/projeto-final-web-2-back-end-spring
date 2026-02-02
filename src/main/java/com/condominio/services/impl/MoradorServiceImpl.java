package com.condominio.services.impl;

import com.condominio.infra.exception.RegraDeNegocioException; // Importante
import com.condominio.models.Apartamento;
import com.condominio.models.Morador;
import com.condominio.models.Role;
import com.condominio.models.StatusUsuario;
import com.condominio.models.Usuario;
import com.condominio.models.repository.ApartamentoRepository;
import com.condominio.models.repository.MoradorRepository;
import com.condominio.models.repository.UsuarioRepository;
import com.condominio.services.MoradorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class MoradorServiceImpl implements MoradorService {

    @Autowired private MoradorRepository moradorRepository;
    @Autowired private ApartamentoRepository apartamentoRepository;
    @Autowired private PasswordEncoder passwordEncoder;
    @Autowired private UsuarioRepository usuarioRepository;

    @Override
    @Transactional
    public Morador salvar(Morador morador) {

        // 1. Validar CPF Duplicado
        if (moradorRepository.findByCpf(morador.getCpf()).isPresent()) {
            throw new RegraDeNegocioException(
                    "CPF_DUPLICADO",
                    "Este CPF já está em uso por outro morador.",
                    "cpf"
            );
        }


        if (morador.getUsuario() != null && usuarioRepository.findByEmail(morador.getUsuario().getEmail()) != null) {
            throw new RegraDeNegocioException(
                    "EMAIL_DUPLICADO",
                    "Este e-mail já está cadastrado no sistema.",
                    "usuario.email"
            );
        }

        if (morador.getApartamento() == null) {
            throw new RegraDeNegocioException(
                    "APARTAMENTO_OBRIGATORIO",
                    "É obrigatório vincular um apartamento ao morador.",
                    "apartamento"
            );
        }


        Long aptId = morador.getApartamento().getId();
        boolean jaExisteMorador = moradorRepository.existsByApartamentoId(aptId);

        if (jaExisteMorador) {

            String numeroApt = apartamentoRepository.findById(aptId)
                    .map(Apartamento::getNumero).orElse("?");

            throw new RegraDeNegocioException(
                    "APARTAMENTO_OCUPADO",
                    "O Apartamento " + numeroApt + " já possui um morador cadastrado.",
                    "apartamento.id"
            );
        }


        Usuario usuario = morador.getUsuario();
        if (usuario != null) {
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            usuario.setRole(Role.MORADOR);
            usuario.setStatus(StatusUsuario.ATIVO);
        }

        Apartamento ap = morador.getApartamento();
        ap.setOcupado(true);
        apartamentoRepository.save(ap);

        return moradorRepository.save(morador);

    }

    @Override
    @Transactional
    public void deletar(Long id) {
        Morador morador = buscarPorId(id);


        if (morador.getApartamento() != null) {
            Apartamento ap = morador.getApartamento();
            ap.setOcupado(false);
            apartamentoRepository.save(ap);
        }

        moradorRepository.deleteById(id);
    }

    @Override
    public List<Morador> listarTodos() {
        return moradorRepository.findAll();
    }

    @Override
    public Morador buscarPorId(Long id) {
        return moradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Morador não encontrado. ID: " + id));
    }


    @Override
    @Transactional
    public void atualizarSenha(Long id, String senhaAtual, String novaSenha) {
        Morador morador = moradorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Morador não encontrado"));

        Usuario usuario = morador.getUsuario();


        if (!passwordEncoder.matches(senhaAtual, usuario.getSenha())) {
            throw new IllegalArgumentException("A senha atual está incorreta.");
        }


        usuario.setSenha(passwordEncoder.encode(novaSenha));
        usuarioRepository.save(usuario);
    }

    @Override
    public Morador buscarPorCpf(String cpf) {
        return moradorRepository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("CPF não encontrado"));
    }
}