package com.algaworks.banco.model.atm;

import com.algaworks.banco.model.Conta;
import com.algaworks.banco.model.pagamento.DocumentoEstornavel;
import com.algaworks.banco.model.pagamento.DocumentoPagavel;

public class CaixaEletronico {

    public void imprimirSaldo(Conta conta) {
        System.out.println("Conta: " + conta.getAgencia() + "/" + conta.getNumero());
        System.out.println("Titular: " + conta.getTitular().getNome());
        System.out.println("Saldo: " + conta.getSaldo());
        System.out.println("Saldo Disponível: " + conta.getSaldoDisponivel());
    }

    public void pagar(DocumentoPagavel documento, Conta conta) {
        if (documento.estaPago()) {
            throw new IllegalStateException("Documeto já está pago");
        }

        conta.sacar(documento.getValorTotal());
        documento.quitarPagamento();
    }

    public void estornarPagamento(DocumentoEstornavel documento, Conta conta) {
        if (!documento.estaPago()){
            throw new IllegalStateException("Documento não está pago");
        }

        conta.depositar(documento.getValorTotal());
        documento.estornaPagamento();
    }
}
