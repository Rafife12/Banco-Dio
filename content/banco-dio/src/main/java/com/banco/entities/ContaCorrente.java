
package com.banco.entities;

import com.banco.enums.TipoConta;

public class ContaCorrente extends Conta {
    public ContaCorrente(String numeroConta, String titular) {
        super(numeroConta, titular, TipoConta.CORRENTE);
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
