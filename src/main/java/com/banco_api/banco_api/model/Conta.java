package com.banco_api.banco_api.model;

import jakarta.persistence.*;

import java.math.BigDecimal;

@Entity
public class Conta {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (unique = true, nullable = false) //NUMERO DA CONTA DEVE SER UNICO
    private String numeroConta;

    @Column(nullable = false)
    private String titular;

    @Column
    private BigDecimal saldo;

    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}

    public String getNumeroConta() { return numeroConta; }
    public void setNumeroConta(String numeroConta) { this.numeroConta = numeroConta; }

    public String getTitular() { return titular; }
    public void setTitular(String titular) { this.titular = titular; }

    public BigDecimal getSaldo() { return saldo; }
    public void setSaldo(BigDecimal saldo) { this.saldo = saldo; }

}
