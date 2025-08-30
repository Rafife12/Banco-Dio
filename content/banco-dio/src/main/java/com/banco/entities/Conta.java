
package com.banco.entities;

import com.banco.enums.TipoConta;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public abstract class Conta {
    private String numeroConta;
    private String titular;
    protected double saldo;
    private TipoConta tipoConta;

    public Conta(String numeroConta, String titular, TipoConta tipoConta) {
        this.numeroConta = numeroConta;
        this.titular = titular;
        this.tipoConta = tipoConta;
        this.saldo = 0.0;
    }

    public void depositar(double valor) {
        saldo += valor;
        System.out.println("Depósito de R$" + valor + " realizado com sucesso.");
    }

    public abstract void sacar(double valor);

    public void transferir(Conta destino, double valor) {
        if (this.saldo >= valor) {
            this.saldo -= valor;
            destino.depositar(valor);
            System.out.println("Transferência de R$" + valor + " realizada com sucesso.");
        } else {
            System.out.println("Saldo insuficiente para transferência.");
        }
    }
}
