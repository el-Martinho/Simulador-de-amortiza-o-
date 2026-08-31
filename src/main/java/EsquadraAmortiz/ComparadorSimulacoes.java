/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

public class ComparadorSimulacoes {

    public double calcularEconomiaJuros(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        return semAmortizacao.jurosTotais
                - comAmortizacao.jurosTotais;
    }

    public double calcularPercentualEconomiaJuros(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        if (semAmortizacao.jurosTotais <= 0) {
            return 0;
        }

        double economiaJuros
                = calcularEconomiaJuros(
                        semAmortizacao,
                        comAmortizacao);

        return (economiaJuros
                / semAmortizacao.jurosTotais) * 100;
    }

    public double calcularReducaoParcela(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        return semAmortizacao.parcelaInicial
                - comAmortizacao.parcelaInicial;
    }

    public double calcularPercentualReducaoParcela(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        if (semAmortizacao.parcelaInicial <= 0) {
            return 0;
        }

        double reducaoParcela
                = calcularReducaoParcela(
                        semAmortizacao,
                        comAmortizacao);

        return (reducaoParcela
                / semAmortizacao.parcelaInicial) * 100;
    }

    public int calcularMesesEconomizados(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        int meses
                = semAmortizacao.totalMeses
                - comAmortizacao.totalMeses;

        if (meses < 0) {
            return 0;
        }

        return meses;
    }

    public double calcularEconomiaTotal(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        return semAmortizacao.totalPago
                - comAmortizacao.totalPago;
    }

    public double calcularEconomiaPorReal(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao,
            double valorAmortizacao) {

        if (valorAmortizacao <= 0) {
            return 0;
        }

        double economiaJuros
                = calcularEconomiaJuros(
                        semAmortizacao,
                        comAmortizacao);

        if (economiaJuros <= 0) {
            return 0;
        }

        return economiaJuros
                / valorAmortizacao;
    }

    public RelatorioFinanceiro gerarRelatorio(
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao) {

        RelatorioFinanceiro relatorio
                = new RelatorioFinanceiro();

        relatorio.jurosAntes
                = semAmortizacao.jurosTotais;

        relatorio.jurosDepois
                = comAmortizacao.jurosTotais;

        relatorio.economiaJuros
                = calcularEconomiaJuros(
                        semAmortizacao,
                        comAmortizacao);

        relatorio.percentualEconomiaJuros
                = calcularPercentualEconomiaJuros(
                        semAmortizacao,
                        comAmortizacao);

        relatorio.parcelaAntes
                = semAmortizacao.parcelaInicial;

        relatorio.parcelaDepois
                = comAmortizacao.parcelaInicial;

        relatorio.reducaoParcela
                = calcularReducaoParcela(
                        semAmortizacao,
                        comAmortizacao);

        relatorio.percentualReducaoParcela
                = calcularPercentualReducaoParcela(
                        semAmortizacao,
                        comAmortizacao);

        relatorio.prazoAntes
                = semAmortizacao.totalMeses;

        relatorio.prazoDepois
                = comAmortizacao.totalMeses;

        relatorio.mesesEconomizados
                = calcularMesesEconomizados(
                        semAmortizacao,
                        comAmortizacao);

        relatorio.totalAntes
                = semAmortizacao.totalPago;

        relatorio.totalDepois
                = comAmortizacao.totalPago;

        relatorio.economiaTotal
                = calcularEconomiaTotal(
                        semAmortizacao,
                        comAmortizacao);

        if (relatorio.economiaJuros > 0) {

            relatorio.recomendacao
                    = "A amortizacao reduziu os juros futuros do financiamento.";

        } else {

            relatorio.recomendacao
                    = "Nesta simulacao nao houve economia de juros.";
        }

        return relatorio;
    }
}
