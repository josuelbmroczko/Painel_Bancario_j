package com.banco_api.banco_api.controller;

import com.banco_api.banco_api.model.Conta;
import com.banco_api.banco_api.repository.ContaRepository;
import com.banco_api.banco_api.service.ContaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;


@RestController
    @RequestMapping("contas")
    public class ContaController{
        @Autowired
        private ContaService contaService;
        
        @Autowired
        private ContaRepository contaRepository;
        
        @PostMapping
        public ResponseEntity<?> criarConta(@RequestBody Conta conta){
            try {
                Conta novaConta = contaService.criarConta(conta);
                return ResponseEntity.ok(novaConta);
            }catch (Exception e){
                return ResponseEntity.badRequest().body(e.getMessage());
            }
        }
        
        
        @GetMapping("/{numeroConta}")
    public ResponseEntity<Conta>buscarConta(@PathVariable String numeroConta){
            return contaRepository.findByNumeroConta(numeroConta).map(conta -> ResponseEntity.ok(conta)).orElse(ResponseEntity.notFound().build());

    }


    @PostMapping("/{numeroConta}/saque")
    public ResponseEntity<String>sacar(@PathVariable String numeroConta, @RequestBody Map<String , String> request){
        try {
            BigDecimal valor = new BigDecimal(request.get("valor"));
            contaService.sacar(numeroConta,valor);
            return ResponseEntity.ok("Saque realizado com sucesso");
        }catch (Exception e){
            return  ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/{numeroConta}/deposito")
    public ResponseEntity<String> depositar(@PathVariable String numeroConta, @RequestBody Map<String, String> request) {
        try {
            BigDecimal valor = new BigDecimal(request.get("valor"));
            contaService.depositar(numeroConta, valor);
            return ResponseEntity.ok("Depósito realizado com sucesso.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }


    @PostMapping("/transferencia")
    public ResponseEntity<String> transferir(@RequestBody Map<String,String>request){
            try {
                String contaOrigem = request.get("contaOrigem");
                String contaDestino = request.get("contaDestino");
                BigDecimal valor = new BigDecimal(request.get("valor"));
                contaService.transferir(contaOrigem,contaDestino,valor);
                return ResponseEntity.ok("Trasferencia realizada com sucesso");
            }catch (Exception e){
                return ResponseEntity.badRequest().body(e.getMessage());
            }
    }

}
