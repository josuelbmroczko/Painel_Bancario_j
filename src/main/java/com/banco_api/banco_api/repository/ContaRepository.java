package com.banco_api.banco_api.repository;

import com.banco_api.banco_api.model.Conta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContaRepository  extends JpaRepository<Conta , Long> {
    Optional<Conta>findByNumeroConta(String numeroConta);
}
