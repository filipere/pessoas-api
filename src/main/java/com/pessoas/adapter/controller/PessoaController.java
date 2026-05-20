package com.pessoas.adapter.controller;

import com.pessoas.adapter.entity.PessoaEntity;
import com.pessoas.core.dtos.PessoaRequest;
import com.pessoas.core.dtos.PessoaResponse;
import com.pessoas.core.service.PessoaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@AllArgsConstructor
@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService service;

    @PostMapping("/cadastrar")
    public PessoaResponse cadastrar(@Valid @RequestBody PessoaRequest request) {
        return service.cadastrarPessoa(request);
    }

    @GetMapping("/buscar-todos")
    public List<PessoaEntity> buscarTodos() {
        return service.buscarTodos();
    }

    @GetMapping("/{id}")
    public Optional<PessoaEntity> buscarPessoa(@PathVariable(value = "id") UUID id) {
        return service.buscarPessoa(id);
    }

    @DeleteMapping("/{id}")
    public String deletarPessoa(@PathVariable(value = "id") UUID id) {
        service.deletarPessoa(id);
        return "Pessoa deletada com sucesso";
    }
}
