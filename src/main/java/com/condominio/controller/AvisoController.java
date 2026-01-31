package com.condominio.controller;

import com.condominio.dto.AvisoDTO;
import com.condominio.models.Aviso;
import com.condominio.services.AvisoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/avisos")
public class AvisoController {

    @Autowired
    private AvisoService avisoService;

    @PostMapping
    public ResponseEntity<Aviso> criar(@RequestBody @Valid AvisoDTO dto, UriComponentsBuilder uriBuilder) {
        Aviso salvo = avisoService.cadastrar(dto);
        URI uri = uriBuilder.path("/avisos/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(uri).body(salvo);
    }


    @GetMapping("/ativos")
    public ResponseEntity<List<AvisoDTO>> listarAtivos(@RequestParam Long moradorId) {

        List<Aviso> lista = avisoService.listarAtivosDoMorador(moradorId);
        return ResponseEntity.ok(lista.stream().map(AvisoDTO::new).toList());
    }


    @GetMapping("/historico")
    public ResponseEntity<List<AvisoDTO>> listarHistorico(@RequestParam Long moradorId) {
        List<Aviso> lista = avisoService.listarHistoricoDoMorador(moradorId);
        return ResponseEntity.ok(lista.stream().map(AvisoDTO::new).toList());
    }

    @PatchMapping("/{id}/ler")
    public ResponseEntity<Void> marcarComoLido(@PathVariable Long id) {
        avisoService.marcarComoLido(id);
        return ResponseEntity.noContent().build();
    }



    @GetMapping
    public ResponseEntity<List<Aviso>> listarTodos() {
        return ResponseEntity.ok(avisoService.listarTodos());
    }

    @GetMapping("/morador/{moradorId}")
    public ResponseEntity<List<Aviso>> buscarPorMorador(@PathVariable Long moradorId) {
        return ResponseEntity.ok(avisoService.buscarPorMorador(moradorId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Aviso> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(avisoService.buscarPorId(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        avisoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}