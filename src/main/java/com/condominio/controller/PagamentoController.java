package com.condominio.controller;

import com.condominio.dto.PagamentoDTO;
import com.condominio.models.Pagamento;
import com.condominio.services.PagamentoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/pagamentos")
public class PagamentoController {

    @Autowired
    private PagamentoService pagamentoService;

    @PostMapping
    public ResponseEntity<Pagamento> criarCobranca(@RequestBody @Valid PagamentoDTO dto, UriComponentsBuilder uriBuilder) {
        Pagamento pagamento = new Pagamento();
        pagamento.setValor(dto.valor());
        pagamento.setDataVencimento(dto.dataVencimento());

        Pagamento salvo = pagamentoService.criarCobranca(pagamento, dto.moradorId());

        URI uri = uriBuilder.path("/pagamentos/{id}").buildAndExpand(salvo.getId()).toUri();
        return ResponseEntity.created(uri).body(salvo);
    }

    @GetMapping("/morador/{moradorId}")
    public ResponseEntity<List<Pagamento>> listarPorMorador(@PathVariable Long moradorId) {
        return ResponseEntity.ok(pagamentoService.listarPorMorador(moradorId));
    }

    @PutMapping("/{id}/pagar")
    public ResponseEntity<Pagamento> confirmarPagamento(@PathVariable Long id) {
        return ResponseEntity.ok(pagamentoService.registrarPagamento(id));
    }
}