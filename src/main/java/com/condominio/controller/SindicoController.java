package com.condominio.controller;
import com.condominio.models.StatusUsuario;
import com.condominio.services.EmailService;
import jakarta.transaction.Transactional;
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


        sindico.setUsuario(usuario);

        Sindico salvo = sindicoService.salvar(sindico);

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

    @GetMapping("/aprovar")
    public ResponseEntity<String> aprovarSindico(@RequestParam String token) {
        sindicoService.aprovarCadastro(token);

        String html = """
        <!DOCTYPE html>
        <html>
        <head>
            <link rel="preconnect" href="https://fonts.googleapis.com">
            <link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
            <link href="https://fonts.googleapis.com/css2?family=Roboto:wght@400;700&display=swap" rel="stylesheet">
            <style>
                body {
                    margin: 0;
                    display: flex;
                    justify-content: center;
                    align-items: center;
                    height: 100vh;
                    background-color: #f0f2f5;
                    font-family: 'Roboto', sans-serif;
                }
                .card {
                    background: white;
                    padding: 2rem;
                    border-radius: 12px;
                    box-shadow: 0 8px 24px rgba(0,0,0,0.1);
                    text-align: center;
                    max-width: 400px;
                }
                h1 { color: #2e7d32; margin-bottom: 10px; }
                p { color: #5f6368; line-height: 1.5; }
                .icon { font-size: 50px; margin-bottom: 20px; }
            </style>
        </head>
        <body>
            <div class="card">
                <div class="icon">✅</div>
                <h1>Sucesso!</h1>
                <p>O cadastro do síndico foi aprovado com sucesso. O acesso ao sistema já está liberado para login.</p>
            </div>
        </body>
        </html>
        """;

        return ResponseEntity.ok()
                .header("Content-Type", "text/html; charset=utf-8")
                .body(html);
    }
}