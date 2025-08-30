
package com.banco.entities;

import com.banco.enums.TipoInvestimento;
import lombok.Getter;

@Getter
public class Investimento {
    private String nome;
    private TipoInvestimento tipo;
    private double valor;

    public Investimento(String nome, TipoInvestimento tipo, double valor) {
        this.nome = nome;
        this.tipo = tipo;
        this.valor = valor;
    }
}
