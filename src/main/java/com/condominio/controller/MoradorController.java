package com.condominio.controller;

import com.condominio.dto.MoradorDTO;
import com.condominio.dto.MoradorResponseDTO;
import com.condominio.models.Apartamento;
import com.condominio.models.Morador;
import com.condominio.models.Role;
import com.condominio.models.Usuario;
import com.condominio.models.repository.ApartamentoRepository;
import com.condominio.models.repository.MoradorRepository; // Adicionado import
import com.condominio.services.ApartamentoService;
import com.condominio.services.MoradorService;
import jakarta.transaction.Transactional;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.util.List;

@RestController
@RequestMapping("/moradores")
public class MoradorController {

    @Autowired
    private MoradorService moradorService;

    @Autowired
    private MoradorRepository moradorRepository; // Injetado para fazer a verificação

    @Autowired
    private ApartamentoService apartamentoService;

    @Autowired
    private ApartamentoRepository apartamentoRepository;

    @PostMapping
    @Transactional
    public ResponseEntity cadastrar(@RequestBody @Valid MoradorDTO dto, UriComponentsBuilder uriBuilder) {
        Morador morador = new Morador();
        morador.setNome(dto.nome());
        morador.setCpf(dto.cpf());
        morador.setTelefone(dto.telefone());
        morador.setDataNascimento(dto.dataNascimento());


        Usuario usuario = new Usuario();
        usuario.setEmail(dto.email());
        String senhaPadrao = dto.cpf().replaceAll("\\D", "");
        usuario.setSenha(senhaPadrao);
        usuario.setRole(Role.MORADOR);
        morador.setUsuario(usuario);

        if (dto.apartamentoId() != null) {
            // 1. Verifica se já existe alguém neste apartamento
            if (moradorRepository.existsByApartamentoId(dto.apartamentoId())) {
                throw new RuntimeException("Erro: Este apartamento já possui um morador cadastrado!");
            }


            Apartamento apartamento = apartamentoRepository.findById(dto.apartamentoId())
                    .orElseThrow(() -> new RuntimeException("Apartamento não encontrado"));
            morador.setApartamento(apartamento);
        } else {
            throw new RuntimeException("Erro: É obrigatório vincular um apartamento.");
        }


        moradorService.salvar(morador);

        var uri = uriBuilder.path("/moradores/{id}").buildAndExpand(morador.getId()).toUri();
        return ResponseEntity.created(uri).body(new MoradorResponseDTO(morador));
    }


    @GetMapping
    public ResponseEntity<List<MoradorResponseDTO>> listar() {
        return ResponseEntity.ok(moradorService.listarTodos().stream().map(MoradorResponseDTO::new).toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MoradorResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(new MoradorResponseDTO(moradorService.buscarPorId(id)));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Morador> atualizar(@PathVariable Long id, @RequestBody MoradorDTO dto) {
        Morador moradorAtualizado = new Morador();
        moradorAtualizado.setNome(dto.nome());
        moradorAtualizado.setTelefone(dto.telefone());
        if (dto.apartamentoId() != null) {
            Apartamento ap = apartamentoService.buscarPorId(dto.apartamentoId());
            moradorAtualizado.setApartamento(ap);
        }
        return ResponseEntity.ok(moradorService.atualizar(id, moradorAtualizado));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        moradorService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}