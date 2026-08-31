/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

import java.text.NumberFormat;
import java.util.Locale;

import java.text.NumberFormat;
import java.util.Locale;

public class ConsultorFinanceiro {

    private final NumberFormat numero
            = NumberFormat.getNumberInstance(
                    new Locale("pt", "BR"));

    public ConsultorFinanceiro() {

        numero.setMinimumFractionDigits(2);
        numero.setMaximumFractionDigits(2);
    }

    private String moeda(double valor) {

        return "R$ " + numero.format(valor);
    }

    public String analisarEconomia(
            RelatorioFinanceiro relatorio) {

        if (relatorio.economiaJuros <= 0) {

            return "Nesta simulacao nao houve economia de juros.";
        }

        return "Voce deixara de pagar aproximadamente "
                + moeda(relatorio.economiaJuros)
                + " em juros futuros.";
    }

    public String analisarPercentualEconomia(
            RelatorioFinanceiro relatorio) {

        if (relatorio.percentualEconomiaJuros <= 0) {

            return "Nao houve reducao percentual dos juros.";
        }

        return "Isso representa uma reducao de aproximadamente "
                + String.format("%.2f", relatorio.percentualEconomiaJuros)
                + "% dos juros restantes.";
    }

    public String analisarParcela(
            RelatorioFinanceiro relatorio) {

        if (relatorio.reducaoParcela <= 0) {

            return "O valor da parcela permaneceu praticamente o mesmo.";
        }

        return "Sua parcela pode cair de "
                + moeda(relatorio.parcelaAntes)
                + " para "
                + moeda(relatorio.parcelaDepois)
                + ", uma reducao de aproximadamente "
                + moeda(relatorio.reducaoParcela)
                + " por mes.";
    }

    public String analisarTempo(
            RelatorioFinanceiro relatorio) {

        if (relatorio.mesesEconomizados <= 0) {

            return "O prazo restante do financiamento permaneceu o mesmo.";
        }

        int anos
                = relatorio.mesesEconomizados / 12;

        int meses
                = relatorio.mesesEconomizados % 12;

        return "Voce pode terminar o financiamento "
                + anos
                + " ano(s) e "
                + meses
                + " mes(es) antes do previsto.";
    }

    public String analisarSaldo(
            double saldoAntes,
            double saldoDepois,
            double valorAmortizacao) {

        return "Ao amortizar "
                + moeda(valorAmortizacao)
                + ", seu saldo devedor cai de "
                + moeda(saldoAntes)
                + " para "
                + moeda(saldoDepois)
                + ".";
    }

    public String analisarPercentualQuitado(
            double percentualAntes,
            double percentualDepois) {

        return "Voce ja havia quitado aproximadamente "
                + String.format("%.2f", percentualAntes)
                + "% do valor financiado. "
                + "Depois da amortizacao, esse percentual passa para "
                + String.format("%.2f", percentualDepois)
                + "%.";
    }

    public String analisarEconomiaPorReal(
            double economiaPorReal) {

        if (economiaPorReal <= 0) {

            return "Nao foi possivel calcular a economia por real amortizado.";
        }

        return "Cada R$ 1,00 amortizado evita aproximadamente "
                + moeda(economiaPorReal)
                + " em juros futuros. "
                + "Isso significa que cada R$ 1.000,00 amortizados evitam aproximadamente "
                + moeda(economiaPorReal * 1000)
                + " em juros.";
    }

    public String gerarResumo(
            RelatorioFinanceiro relatorio,
            double saldoAntes,
            double saldoDepois,
            double valorAmortizacao,
            double percentualQuitadoAntes,
            double percentualQuitadoDepois,
            double economiaPorReal,
            int opcaoAmortizacao) {

        StringBuilder resumo
                = new StringBuilder();

        resumo.append(
                analisarSaldo(
                        saldoAntes,
                        saldoDepois,
                        valorAmortizacao));

        resumo.append("\n\n");

        resumo.append(
                analisarEconomia(
                        relatorio));

        resumo.append("\n");

        resumo.append(
                analisarPercentualEconomia(
                        relatorio));

        resumo.append("\n\n");

        if (opcaoAmortizacao == 1) {

            resumo.append(
                    analisarParcela(
                            relatorio));

        } else {

            resumo.append(
                    analisarTempo(
                            relatorio));
        }

        resumo.append("\n\n");

        resumo.append(
                analisarPercentualQuitado(
                        percentualQuitadoAntes,
                        percentualQuitadoDepois));

        resumo.append("\n\n");

        resumo.append(
                analisarEconomiaPorReal(
                        economiaPorReal));

        return resumo.toString();
    }
}
