package com.condominio.controller;

import com.condominio.dto.BlocoDTO;
import com.condominio.models.Bloco;
import com.condominio.services.BlocoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/blocos")
public class BlocoController {

    @Autowired
    private BlocoService blocoService;
    @Valid
    @PostMapping
    public ResponseEntity<Bloco> cadastrar(@RequestBody @Valid BlocoDTO dto, UriComponentsBuilder uriBuilder) {
        Bloco bloco = new Bloco();
        bloco.setLetra(dto.letra());
        bloco.setDescricao(dto.descricao());

        Bloco salvo = blocoService.salvar(bloco);

        URI uri = uriBuilder.path("/blocos/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(uri).body(salvo);
    }

    @GetMapping
    public ResponseEntity<List<Bloco>> listar() {
        return ResponseEntity.ok(blocoService.listarTodos());
    }
}