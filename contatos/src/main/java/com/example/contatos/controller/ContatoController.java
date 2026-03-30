package com.example.contatos.controller;

import com.example.contatos.entity.Contato;
import com.example.contatos.service.ContatoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/contatos")
@RequiredArgsConstructor
@Tag(name = "Contatos", description = "API para gerenciamento de contatos pessoais")
public class ContatoController {

    private final ContatoService service;

    @GetMapping
    @Operation(summary = "Listar todos os contatos", description = "Retorna uma lista com todos os contatos cadastrados")
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    public ResponseEntity<List<Contato>> listarTodos() {
        return ResponseEntity.ok(service.listarTodos());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar contato por ID", description = "Retorna um contato específico pelo seu ID")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contato encontrado"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    public ResponseEntity<Contato> buscarPorId(
            @Parameter(description = "ID do contato") @PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/pesquisa")
    @Operation(summary = "Pesquisar contatos por nome", description = "Retorna contatos cujo nome contenha o termo pesquisado (case-insensitive)")
    @ApiResponse(responseCode = "200", description = "Pesquisa realizada com sucesso")
    public ResponseEntity<List<Contato>> pesquisarPorNome(
            @Parameter(description = "Termo de busca para o nome") @RequestParam String nome) {
        return ResponseEntity.ok(service.pesquisarPorNome(nome));
    }

    @PostMapping
    @Operation(summary = "Criar novo contato", description = "Cadastra um novo contato no sistema")
    @ApiResponses({
        @ApiResponse(responseCode = "201", description = "Contato criado com sucesso"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Contato> criar(@Valid @RequestBody Contato contato) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(contato));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar contato", description = "Atualiza os dados de um contato existente")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Contato atualizado com sucesso"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado"),
        @ApiResponse(responseCode = "400", description = "Dados inválidos")
    })
    public ResponseEntity<Contato> atualizar(
            @Parameter(description = "ID do contato") @PathVariable Long id,
            @Valid @RequestBody Contato contato) {
        return ResponseEntity.ok(service.atualizar(id, contato));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Deletar contato", description = "Remove um contato do sistema pelo seu ID")
    @ApiResponses({
        @ApiResponse(responseCode = "204", description = "Contato removido com sucesso"),
        @ApiResponse(responseCode = "404", description = "Contato não encontrado")
    })
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do contato") @PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
