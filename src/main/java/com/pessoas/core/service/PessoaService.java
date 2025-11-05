package com.pessoas.core.service;

import com.pessoas.adapter.entity.PessoaEntity;
import com.pessoas.core.dtos.PessoaRequest;
import com.pessoas.core.dtos.PessoaResponse;
import com.pessoas.core.ports.PessoaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class PessoaService {

    private final PessoaRepository repository;

    public PessoaResponse cadastrarPessoa(PessoaRequest request) {
        if(repository.existsByCpf(request.getCpf())) {
            throw new RuntimeException("CPF já cadastrodo");
        }

        PessoaEntity pessoa = new PessoaEntity();
        pessoa.setNome(request.getNome());
        pessoa.setCep(request.getCpf());
        pessoa.setEmail(request.getEmail());
        pessoa.setTelefone(request.getTelefone());
        pessoa.setDataNascimento(request.getDataNascimento());
        pessoa.setAtivo(true);

        PessoaEntity salvo = repository.save(pessoa);
        return new PessoaResponse(salvo);
    }
}
