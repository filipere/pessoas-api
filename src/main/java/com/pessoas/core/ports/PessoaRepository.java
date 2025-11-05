package com.pessoas.core.ports;

import com.pessoas.adapter.entity.PessoaEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<PessoaEntity, Long> {
    boolean existsByCpf(String cpf);
}
