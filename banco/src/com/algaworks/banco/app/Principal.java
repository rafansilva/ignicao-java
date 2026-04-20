package com.algaworks.banco.app;

import com.algaworks.banco.model.*;
import com.algaworks.banco.model.atm.CaixaEletronico;
import com.algaworks.banco.model.excecao.SaldoInsuficienteException;
import com.algaworks.banco.model.pagamento.Boleto;
import com.algaworks.banco.model.pagamento.Holerite;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Principal {

    public static void main(String[] args) {
        Pessoa titular1 = new Pessoa();
        titular1.setNome("Rafael Silva");
        titular1.setDocumento("12312312312");
        titular1.setRendimentoAnual(new BigDecimal("15000"));
        titular1.setTipoPessoa(TipoPessoa.JURIDICA);
        titular1.setDataUltimaAtualizacao(LocalDateTime.parse("2026-02-26T22:18"));



        System.out.println(titular1.getDataUltimaAtualizacao());

        System.out.println();

        Pessoa titular2 = new Pessoa();
        titular2.setNome("Gabriel Silva");
        titular2.setDocumento("22223231323");

        CaixaEletronico caixaEletronico = new CaixaEletronico();

        ContaInvestimento minhaConta = new ContaInvestimento(titular1, 123, 987);

        ContaEspecial suaConta = new ContaEspecial(titular2, 443, 233, new BigDecimal("1000"));

        Conta conta = minhaConta;
        try {
            minhaConta.depositar(new BigDecimal("30000"));
            minhaConta.sacar(new BigDecimal("1000"));
//        minhaConta.creditarRendimento(0.8);
//        minhaConta.debitarTarifaMensal();

            suaConta.depositar(new BigDecimal("30000"));
            suaConta.sacar(new BigDecimal("1000"));
            suaConta.debitarTarifaMensal();

            Boleto boletoEscola = new Boleto(titular2, new BigDecimal("35000"));
            Holerite salarioFuncionario = new Holerite(titular2, new BigDecimal("100"), 160);

            caixaEletronico.pagar(boletoEscola, minhaConta);
            caixaEletronico.pagar(salarioFuncionario, minhaConta);

            caixaEletronico.estornarPagamento(boletoEscola, minhaConta);

            boletoEscola.imprimirRecibo();
            salarioFuncionario.imprimirRecibo();

//        System.out.println("Boleto pago: " + boletoEscola.estaPago());
//        System.out.println("Salário pago: " + salarioFuncionario.estaPago());

        } catch (SaldoInsuficienteException e) {
            System.out.println("Erro ao executar operação na conta: " + e.getMessage());
        }

        caixaEletronico.imprimirSaldo(minhaConta);
        System.out.println();
        caixaEletronico.imprimirSaldo(suaConta);

    }
}
