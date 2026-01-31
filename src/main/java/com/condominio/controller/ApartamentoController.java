package com.condominio.controller;

import com.condominio.dto.ApartamentoDTO;
import com.condominio.models.Apartamento;
import com.condominio.models.Bloco;
import com.condominio.models.repository.BlocoRepository;
import com.condominio.services.ApartamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/apartamentos")
public class ApartamentoController {

    @Autowired
    private BlocoRepository blocoRepository;
    @Autowired
    private ApartamentoService apartamentoService;

    @PostMapping
    public ResponseEntity<Apartamento> cadastrar(@RequestBody @Valid ApartamentoDTO dto, UriComponentsBuilder uriBuilder) {
        Apartamento apartamento = new Apartamento();
        apartamento.setNumero(dto.numero());
        apartamento.setAndar(dto.andar());


        if (dto.blocoLetra() != null && !dto.blocoLetra().isBlank()) {
            Bloco bloco = blocoRepository.findByLetra(dto.blocoLetra())
                    .orElseThrow(() -> new RuntimeException("Bloco não encontrado com a letra: " + dto.blocoLetra()));

            apartamento.setBloco(bloco);
        } else {
            throw new RuntimeException("É obrigatório informar a letra do bloco!");
        }

        Apartamento salvo = apartamentoService.salvar(apartamento);

        URI uri = uriBuilder.path("/apartamentos/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(uri).body(salvo);
    }
    @GetMapping
    public ResponseEntity<List<Apartamento>> listarTodos() {
        return ResponseEntity.ok(apartamentoService.listarDisponiveis());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apartamento> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(apartamentoService.buscarPorId(id));
    }

    @GetMapping("/bloco/{letra}")
    public ResponseEntity<List<Apartamento>> buscarPorBloco(@PathVariable String letra) {
        return ResponseEntity.ok(apartamentoService.buscarPorBloco(letra));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Apartamento> atualizar(@PathVariable Long id, @RequestBody @Valid ApartamentoDTO dto) {
        Apartamento apartamento = new Apartamento();
        apartamento.setNumero(dto.numero());
        apartamento.setAndar(dto.andar());



        return ResponseEntity.ok(apartamentoService.atualizar(id, apartamento));
    }


}