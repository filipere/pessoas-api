package com.pessoas.core.ports;

import com.pessoas.adapter.entity.PessoaEntity;
import com.pessoas.core.dtos.PessoaResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface PessoaRepository extends JpaRepository<PessoaEntity, UUID> {

    boolean existsByCpf(String cpf);

    Optional<PessoaEntity> findById(UUID id);

}