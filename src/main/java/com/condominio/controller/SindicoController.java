package com.condominio.controller;
import com.condominio.models.StatusUsuario;
import com.condominio.services.EmailService;
import org.springframework.security.crypto.password.PasswordEncoder;
import com.condominio.dto.SindicoDTO;
import com.condominio.models.Role;
import com.condominio.models.Sindico;
import com.condominio.models.Usuario;
import com.condominio.services.SindicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;


@RestController
@RequestMapping("/sindicos")
public class SindicoController {

    @Autowired
    private SindicoService sindicoService;
    @Autowired
    private EmailService emailService;

    @PostMapping
    public ResponseEntity<Sindico> cadastrar(@RequestBody @Valid SindicoDTO dto, UriComponentsBuilder uriBuilder) {
        Sindico sindico = new Sindico();
        sindico.setNome(dto.nome());
        sindico.setCpf(dto.cpf());
        sindico.setTelefone(dto.telefone());
        sindico.setDataInicio(dto.dataInicio());
        sindico.setDataFim(dto.dataFim());



        Usuario usuario = new Usuario(dto.email(), dto.senha(), Role.SINDICO);

        usuario.setStatus(StatusUsuario.AGUARDANDO_APROVACAO);
        sindico.setUsuario(usuario);

        // O método salvar do Service já tem a lógica de criptografia dentro dele
        Sindico salvo = sindicoService.salvar(sindico);

        emailService.notificarSolicitacaoAcesso(salvo.getNome(), dto.email(), salvo.getUsuario().getId());

        URI uri = uriBuilder.path("/sindicos/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(uri).body(salvo);
    }
    @GetMapping
    public ResponseEntity<List<Sindico>> listar() {
        return ResponseEntity.ok(sindicoService.listarTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Sindico> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(sindicoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Sindico> atualizar(@PathVariable Long id, @RequestBody SindicoDTO dto) {
        Sindico sindico = new Sindico();
        sindico.setNome(dto.nome());
        sindico.setTelefone(dto.telefone());
        sindico.setDataFim(dto.dataFim());


        return ResponseEntity.ok(sindicoService.atualizar(id, sindico));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        sindicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/aprovar/{idUsuario}")
    public ResponseEntity<String> aprovarSindico(@PathVariable Long idUsuario) {
        sindicoService.aprovarCadastro(idUsuario);
        return ResponseEntity.ok("<h1>Sucesso!</h1><p>O cadastro do síndico foi aprovado e ele já pode fazer login.</p>");
    }
}