
package com.banco.repositories;

import com.banco.entities.Conta;
import java.util.ArrayList;
import java.util.List;

public class ContaRepository {
    private final List<Conta> contas = new ArrayList<>();

    public void salvar(Conta conta) {
        contas.add(conta);
    }

    public Conta buscarPorNumero(String numeroConta) {
        return contas.stream()
                .filter(c -> c.getNumeroConta().equals(numeroConta))
                .findFirst()
                .orElse(null);
    }

    public List<Conta> listar() {
        return contas;
    }
}
