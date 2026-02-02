package com.condominio.controller;

import com.condominio.dto.MultaDTO;
import com.condominio.models.Morador;
import com.condominio.models.Multa;
import com.condominio.services.MoradorService;
import com.condominio.services.MultaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/multas")
public class MultaController {

    @Autowired
    private MultaService multaService;

    @Autowired
    private MoradorService moradorService;

    @PostMapping
    public ResponseEntity<Multa> aplicarMulta(@RequestBody @Valid MultaDTO dto, UriComponentsBuilder uriBuilder) {
        Multa multa = new Multa();
        multa.setMotivo(dto.motivo());
        multa.setValor(dto.valor());


        if (dto.dataInfracao() != null) {
            multa.setDataAplicacao(dto.dataInfracao());
        } else {
            multa.setDataAplicacao(LocalDate.now());
        }

        Morador morador = moradorService.buscarPorId(dto.moradorId());

        Multa salva = multaService.aplicarMulta(multa, morador.getId());

        URI uri = uriBuilder.path("/multas/{id}").buildAndExpand(salva.getId()).toUri();
        return ResponseEntity.created(uri).body(salva);
    }

    @GetMapping
    public ResponseEntity<List<Multa>> listarTodas() {
        return ResponseEntity.ok(multaService.listarTodas());
    }

    @GetMapping("/morador/{moradorId}")
    public ResponseEntity<List<Multa>> buscarMultasDoMorador(@PathVariable Long moradorId) {
        return ResponseEntity.ok(multaService.buscarPorMorador(moradorId));
    }

    @PutMapping("/{id}/pagar")
    public ResponseEntity<Multa> registrarPagamento(@PathVariable Long id) {
        return ResponseEntity.ok(multaService.pagarMulta(id));
    }

    @GetMapping("/exportar")
    public ResponseEntity<byte[]> exportarRelatorio() {
        byte[] dados = multaService.exportarRelatorioMultas();

        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=multas.csv")
                .header(HttpHeaders.CONTENT_TYPE, "text/csv; charset=UTF-8")
                .body(dados);
    }
}