package br.com.controlefinanceiro;

import java.util.ArrayList;
import java.util.List;

public class Saldo {

    private double saldoAtual;
    private List<Despesa> despesas;

    public Saldo(double saldoInicial) {
        this.saldoAtual = saldoInicial;
        this.despesas = new ArrayList<>();
    }

    public void adicionarSaldo(double valor) {
        if (valor <= 0) {
            return;
        }
        saldoAtual += valor;
    }

    public boolean registrarDespesa(Despesa despesa) {
        if (despesa.getValor() <= 0) {
            return false;
        }

        if (despesa.getValor() > saldoAtual) {
            return false;
        }

        saldoAtual -= despesa.getValor();
        despesas.add(despesa);
        return true;
    }

    public double getSaldoAtual() {
        return saldoAtual;
    }

    public List<Despesa> getDespesas() {
        return despesas;
    }
    public void mostrarGastosPorCategoria() {

        for (Categoria categoria : Categoria.values()) {
            double total = 0;

            for (Despesa despesa : despesas) {
                if (despesa.getCategoria() == categoria) {
                    total += despesa.getValor();
                }
            }

            System.out.println(categoria + ": R$ " + total);
        }
    }
}