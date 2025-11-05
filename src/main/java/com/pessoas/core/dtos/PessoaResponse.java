package com.pessoas.core.dtos;

import com.pessoas.adapter.entity.PessoaEntity;
import lombok.*;

import java.time.LocalDate;
import java.util.UUID;

@Data
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class PessoaResponse {

    private UUID id;
    private String nome;
    private String email;
    private String telefone;
    private LocalDate dataNascimento;
    private Boolean ativo;

    public PessoaResponse(PessoaEntity pessoa) {
        this.id = pessoa.getId();
        this.nome = pessoa.getNome();
        this.email = pessoa.getEmail();
        this.telefone = pessoa.getTelefone();
        this.dataNascimento = pessoa.getDataNascimento();
        this.ativo = pessoa.getAtivo();
    }
}
