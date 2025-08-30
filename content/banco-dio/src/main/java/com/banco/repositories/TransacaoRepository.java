
package com.banco.repositories;

import com.banco.entities.Transacao;
import java.util.ArrayList;
import java.util.List;

public class TransacaoRepository {
    private final List<Transacao> transacoes = new ArrayList<>();

    public void salvar(Transacao transacao) {
        transacoes.add(transacao);
    }

    public List<Transacao> listar() {
        return transacoes;
    }
}
