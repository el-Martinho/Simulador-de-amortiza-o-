/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

public class Calculadora {

    public double calcularJurosMensal(
            Financiamento financiamento) {

        return (financiamento.jurosFinanciamento / 100) / 12;
    }

    public double calcularJurosMensal(
            double jurosAnual) {

        return (jurosAnual / 100) / 12;
    }

    public double calcularParcelaPrice(
            Financiamento financiamento) {

        return calcularParcelaPrice(
                financiamento.saldoDevedor,
                financiamento.jurosFinanciamento,
                financiamento.prazo
        );
    }

    public double calcularParcelaPrice(
            double saldo,
            double jurosAnual,
            int prazo) {

        if (saldo <= 0) {
            return 0;
        }

        if (prazo <= 0) {
            return 0;
        }

        double jurosMensal
                = calcularJurosMensal(jurosAnual);

        if (jurosMensal == 0) {

            return saldo / prazo;
        }

        double numerador
                = saldo * jurosMensal;

        double denominador
                = 1 - Math.pow(
                        1 + jurosMensal,
                        -prazo);

        return numerador / denominador;
    }

    public double calcularTotalPagoPrice(
            Financiamento financiamento) {

        double parcela
                = calcularParcelaPrice(
                        financiamento);

        return parcela
                * financiamento.prazo;
    }

    public double calcularJurosTotaisPrice(
            Financiamento financiamento) {

        double totalPago
                = calcularTotalPagoPrice(
                        financiamento);

        return totalPago
                - financiamento.saldoDevedor;
    }

    public double calcularPercentualAmortizado(
            double saldoDevedor,
            double valorAmortizacao) {

        if (saldoDevedor <= 0) {
            return 0;
        }

        return (valorAmortizacao
                / saldoDevedor) * 100;
    }

    public double calcularNovoSaldo(
            double saldoDevedor,
            double valorAmortizacao) {

        double novoSaldo
                = saldoDevedor
                - valorAmortizacao;

        if (novoSaldo < 0) {
            novoSaldo = 0;
        }

        return novoSaldo;
    }

    public double calcularTotalPago(
            Financiamento financiamento) {

        return calcularTotalPagoPrice(financiamento);
    }

    public double calcularJurosTotais(
            Financiamento financiamento) {

        return calcularJurosTotaisPrice(financiamento);
    }

}
