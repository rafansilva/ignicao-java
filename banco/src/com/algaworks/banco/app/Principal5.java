package com.algaworks.banco.app;

import com.algaworks.banco.model.Banco;
import com.algaworks.banco.model.Conta;

import java.math.BigDecimal;
import java.util.Optional;

public class Principal5 {


    public static void main(String[] args) {
        Banco banco = new Banco();

        BigDecimal saldo = banco.buscar(123, 222)
                .map(Conta::getSaldo)
                .orElse(BigDecimal.ZERO);

        System.out.println(saldo);


//        Conta contaEncontrada = banco.buscar(123,333)
//                .orElseThrow(() -> new RuntimeException("Conta não encontrada"));
//
//        System.out.println(contaEncontrada.getSaldo());
//


//        contaOptional.ifPresent(conta -> System.out.println(conta.getSaldo()));

//        if (contaOptional.isPresent()) {
//            Conta contaEncontrada = contaOptional.get();
//            System.out.println(contaEncontrada.getSaldo());
//        }



//        Optional<Conta> contaOptional = banco.buscar(123,333);
//
//        Conta contaEncontrada = contaOptional.get();
//
//        // NoSuchElementException
//        System.out.println(contaEncontrada.getSaldo());



        // Tratamento normal para NullPointerException
//        Conta contaEncontrada = banco.buscar(123, 333);
//
//        if (contaEncontrada != null) {
//            System.out.println(contaEncontrada.getSaldo());
//        }
    }
}
