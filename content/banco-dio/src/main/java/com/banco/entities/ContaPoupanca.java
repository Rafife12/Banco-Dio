
package com.banco.entities;

import com.banco.enums.TipoConta;

public class ContaPoupanca extends Conta {
    public ContaPoupanca(String numeroConta, String titular) {
        super(numeroConta, titular, TipoConta.POUPANCA);
    }

    @Override
    public void sacar(double valor) {
        if (getSaldo() >= valor) {
            setSaldo(getSaldo() - valor);
            System.out.println("Saque de R$" + valor + " realizado com sucesso.");
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}
