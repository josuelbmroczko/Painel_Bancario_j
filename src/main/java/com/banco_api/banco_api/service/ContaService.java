package com.banco_api.banco_api.service;

import com.banco_api.banco_api.model.Conta;
import com.banco_api.banco_api.repository.ContaRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
public class ContaService {
    @Autowired
    private ContaRepository contaRepository;

    public Conta criarConta(Conta conta){
        if(conta.getSaldo().compareTo(BigDecimal.ZERO)<0){
            throw  new IllegalArgumentException("Saldo menor que zero nao é permitido ");
        }
        return contaRepository.save(conta);
    }

@Transactional
    public void depositar(String numeroConta,BigDecimal valor){
        Conta conta = contaRepository.findByNumeroConta(numeroConta).orElseThrow(()->new RuntimeException("Conta nao encontrada"));
        if(valor.compareTo(BigDecimal.ZERO)<=0){
            throw new IllegalArgumentException("Valor do deposito deve ser positivo");
        }
    conta.setSaldo(conta.getSaldo().add(valor));
    contaRepository.save(conta);
    }

@Transactional
    public void sacar (String numeroConta,BigDecimal valor){
        Conta conta = contaRepository.findByNumeroConta(numeroConta).orElseThrow(()->new RuntimeException("Conta ao encontrada"));

        if(valor.compareTo(BigDecimal.ZERO)<=0){
            throw  new IllegalArgumentException("Valor do saque deve ser positivo");
        }
        if(conta.getSaldo().compareTo(valor)<0){
            throw new RuntimeException("Saldo insuficiente");
        }

        conta.setSaldo(conta.getSaldo().subtract(valor));
        contaRepository.save(conta);
}


@Transactional
    public void transferir(String contaOrigemNum,String contaDestinoNum,BigDecimal valor){
        sacar(contaOrigemNum,valor);
        depositar(contaDestinoNum,valor);
    }
}
