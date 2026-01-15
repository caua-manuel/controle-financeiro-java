package br.com.controlefinanceiro;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Saldo saldo = new Saldo(500);
        System.out.println("Saldo Inicial: " + saldo.getSaldoAtual());

        int opcao = 0;
        Scanner sc = new Scanner(System.in);

        while (opcao != 3) {
            System.out.println("Digite 1 para adicionar saldo: ");
            System.out.println("Digite 2 para adicionar despesa: ");
            System.out.println("Digite 3 para mostrar gastos por categoria: ");
            opcao = sc.nextInt();
            sc.nextLine();

            if (opcao == 1) {
                System.out.println("Quanto de saldo vai adicionar?: ");
                double valor = sc.nextDouble();
                saldo.adicionarSaldo(valor);
                System.out.println("Saldo atual é de: " + saldo.getSaldoAtual());
            }
            else if (opcao == 2) {
                System.out.print("Descrição da despesa: ");
                String descricao = sc.nextLine();

                System.out.print("Valor da despesa: ");
                double valor = sc.nextDouble();
                sc.nextLine();

                System.out.println("Categorias disponíveis:");
                for (Categoria c : Categoria.values()) {
                    System.out.println("- " + c);
                }

                System.out.print("Digite a categoria: ");
                Categoria categoria = Categoria.valueOf(sc.nextLine().toUpperCase());

                Despesa despesa = new Despesa(
                        valor,
                        descricao,
                        LocalDate.now(),
                        categoria
                );

                boolean sucesso = saldo.registrarDespesa(despesa);

                if (sucesso) {
                    System.out.println("Despesa registrada!");
                    System.out.println("Saldo atual: " + saldo.getSaldoAtual());
                } else {
                    System.out.println("Erro: saldo insuficiente ou valor inválido.");
                }
            }
            else if ( opcao == 3) {
                saldo.mostrarGastosPorCategoria();

            }
            else {
                System.out.println("Opção Invalida");
            }
        }


    }
}
