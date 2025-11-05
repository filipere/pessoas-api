package com.pessoas.adapter.controller;

import com.pessoas.core.dtos.PessoaRequest;
import com.pessoas.core.dtos.PessoaResponse;
import com.pessoas.core.service.PessoaService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/pessoas")
public class PessoaController {

    private final PessoaService service;

    @PostMapping("/cadastrar")
    public PessoaResponse cadastrar(@Valid @RequestBody PessoaRequest request) {
        return service.cadastrarPessoa(request);
    }
}
