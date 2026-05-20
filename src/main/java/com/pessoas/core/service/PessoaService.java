package com.pessoas.core.service;

import com.pessoas.adapter.entity.PessoaEntity;
import com.pessoas.core.dtos.PessoaRequest;
import com.pessoas.core.dtos.PessoaResponse;
import com.pessoas.core.ports.PessoaRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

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
        pessoa.setCpf(request.getCpf());
        pessoa.setEmail(request.getEmail());
        pessoa.setTelefone(request.getTelefone());
        pessoa.setDataNascimento(request.getDataNascimento());
        pessoa.setCep(request.getCep());
        pessoa.setLogradouro(request.getLogradouro());
        pessoa.setNumero(request.getNumero());
        pessoa.setComplemento(request.getComplemento());
        pessoa.setBairro(request.getBairro());
        pessoa.setCidade(request.getCidade());
        pessoa.setEstado(request.getEstado());
        pessoa.setAtivo(true);

        PessoaEntity salvo = repository.save(pessoa);
        return new PessoaResponse(salvo);
    }

    public List<PessoaEntity> buscarTodos() {
        return repository.findAll();
    }

    public Optional<PessoaEntity> buscarPessoa(UUID id) {
        return repository.findById(id);
    }

    public void deletarPessoa(UUID id) {
        repository.deleteById(id);
    }
}
