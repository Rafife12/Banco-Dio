
package com.banco;

import com.banco.entities.*;
import com.banco.enums.*;
import com.banco.repositories.*;

import java.util.Scanner;
import java.time.LocalDateTime;

public class Main {
    private static final ContaRepository contaRepo = new ContaRepository();
    private static final InvestimentoRepository invRepo = new InvestimentoRepository();
    private static final TransacaoRepository transRepo = new TransacaoRepository();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean rodando = true;
        while (rodando) {
            System.out.println("\n--- MENU BANCO ---");
            System.out.println("1 - Criar conta");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Transferir via PIX");
            System.out.println("5 - Criar investimento");
            System.out.println("6 - Consultar histórico");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            int opcao = sc.nextInt();
            sc.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> criarConta();
                case 2 -> depositar();
                case 3 -> sacar();
                case 4 -> transferir();
                case 5 -> criarInvestimento();
                case 6 -> mostrarHistorico();
                case 0 -> rodando = false;
                default -> System.out.println("Opção inválida!");
            }
        }
        System.out.println("Encerrando sistema. Obrigado!");
    }

    private static void criarConta() {
        System.out.print("Número da conta: ");
        String numero = sc.nextLine();
        System.out.print("Titular: ");
        String titular = sc.nextLine();
        System.out.print("Tipo (1-Corrente, 2-Poupança): ");
        int tipo = sc.nextInt(); sc.nextLine();

        Conta conta;
        if (tipo == 1) conta = new ContaCorrente(numero, titular);
        else conta = new ContaPoupanca(numero, titular);

        contaRepo.salvar(conta);
        System.out.println("Conta criada com sucesso!");
    }

    private static void depositar() {
        System.out.print("Número da conta: ");
        String numero = sc.nextLine();
        Conta conta = contaRepo.buscarPorNumero(numero);
        if (conta != null) {
            System.out.print("Valor do depósito: ");
            double valor = sc.nextDouble(); sc.nextLine();
            conta.depositar(valor);
            transRepo.salvar(new Transacao(TipoTransacao.DEPOSITO, valor, LocalDateTime.now(), "Depósito"));
        } else System.out.println("Conta não encontrada.");
    }

    private static void sacar() {
        System.out.print("Número da conta: ");
        String numero = sc.nextLine();
        Conta conta = contaRepo.buscarPorNumero(numero);
        if (conta != null) {
            System.out.print("Valor do saque: ");
            double valor = sc.nextDouble(); sc.nextLine();
            conta.sacar(valor);
            transRepo.salvar(new Transacao(TipoTransacao.SAQUE, valor, LocalDateTime.now(), "Saque"));
        } else System.out.println("Conta não encontrada.");
    }

    private static void transferir() {
        System.out.print("Conta origem: ");
        String origem = sc.nextLine();
        System.out.print("Conta destino: ");
        String destino = sc.nextLine();
        Conta cOrigem = contaRepo.buscarPorNumero(origem);
        Conta cDestino = contaRepo.buscarPorNumero(destino);
        if (cOrigem != null && cDestino != null) {
            System.out.print("Valor da transferência: ");
            double valor = sc.nextDouble(); sc.nextLine();
            cOrigem.transferir(cDestino, valor);
            transRepo.salvar(new Transacao(TipoTransacao.PIX, valor, LocalDateTime.now(), "Transferência via PIX"));
        } else System.out.println("Uma das contas não foi encontrada.");
    }

    private static void criarInvestimento() {
        System.out.print("Nome do investimento: ");
        String nome = sc.nextLine();
        System.out.print("Tipo (1-Renda Fixa, 2-Renda Variável): ");
        int tipo = sc.nextInt(); sc.nextLine();
        System.out.print("Valor: ");
        double valor = sc.nextDouble(); sc.nextLine();

        TipoInvestimento t = (tipo == 1) ? TipoInvestimento.RENDA_FIXA : TipoInvestimento.RENDA_VARIAVEL;
        Investimento inv = new Investimento(nome, t, valor);
        invRepo.salvar(inv);
        System.out.println("Investimento criado com sucesso!");
    }

    private static void mostrarHistorico() {
        System.out.println("\n--- Histórico de Transações ---");
        transRepo.listar().forEach(t -> 
            System.out.println(t.tipo() + " | R$" + t.valor() + " | " + t.data() + " | " + t.descricao())
        );
    }
}
