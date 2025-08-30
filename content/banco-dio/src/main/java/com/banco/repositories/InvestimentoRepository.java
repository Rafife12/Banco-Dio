
package com.banco.repositories;

import com.banco.entities.Investimento;
import java.util.ArrayList;
import java.util.List;

public class InvestimentoRepository {
    private final List<Investimento> investimentos = new ArrayList<>();

    public void salvar(Investimento investimento) {
        investimentos.add(investimento);
    }

    public List<Investimento> listar() {
        return investimentos;
    }
}
