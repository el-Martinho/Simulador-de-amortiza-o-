package EsquadraAmortiz;

public class ComparadorCenariosAmortizacao {

    private MotorAmortizacaoMensal motorMensal;

    public ComparadorCenariosAmortizacao() {

        motorMensal =
                new MotorAmortizacaoMensal();
    }

    public void compararCenarios(
            Financiamento financiamento,
            ResultadoSimulacao semAmortizacao,
            double valorMaximoMensal) {

        validarDados(
                financiamento,
                semAmortizacao,
                valorMaximoMensal
        );

        double[] cenarios =
                criarCenarios(
                        valorMaximoMensal
                );

        System.out.println();
        System.out.println("========================================");
        System.out.println("     CENARIOS DE AMORTIZACAO MENSAL");
        System.out.println("========================================");

        System.out.println();

        System.out.println(
                "Saldo atual...............: "
                + Formatador.moeda(
                        financiamento.saldoDevedor));

        System.out.println(
                "Prazo atual...............: "
                + semAmortizacao.totalMeses
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        semAmortizacao.totalMeses));

        System.out.println(
                "Juros sem estrategia......: "
                + Formatador.moeda(
                        semAmortizacao.jurosTotais));

        System.out.println();
        System.out.println("----------------------------------------");

        for (double extraMensal : cenarios) {

            Financiamento financiamentoCenario =
                    financiamento.copiar();

            financiamentoCenario.valorAmortizacao =
                    0;

            ResultadoSimulacao resultado =
                    motorMensal.simularAteQuitar(
                            financiamentoCenario,
                            extraMensal
                    );

            exibirCenario(
                    extraMensal,
                    semAmortizacao,
                    resultado
            );
        }

        System.out.println("========================================");
    }

    private double[] criarCenarios(
            double valorMaximoMensal) {

        return new double[] {
                arredondarCentavos(
                        valorMaximoMensal * 0.25),

                arredondarCentavos(
                        valorMaximoMensal * 0.50),

                arredondarCentavos(
                        valorMaximoMensal * 0.75),

                arredondarCentavos(
                        valorMaximoMensal)
        };
    }

    private void exibirCenario(
            double extraMensal,
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao resultado) {

        int mesesEconomizados =
                semAmortizacao.totalMeses
                - resultado.totalMeses;

        if (mesesEconomizados < 0) {

            mesesEconomizados =
                    0;
        }

        double economiaJuros =
                semAmortizacao.jurosTotais
                - resultado.jurosTotais;

        if (economiaJuros < 0) {

            economiaJuros =
                    0;
        }

        double percentualEconomia =
                0;

        if (semAmortizacao.jurosTotais > 0) {

            percentualEconomia =
                    (economiaJuros
                    / semAmortizacao.jurosTotais)
                    * 100;
        }

        System.out.println();

        System.out.println(
                "EXTRA MENSAL: "
                + Formatador.moeda(
                        extraMensal));

        System.out.println(
                "Quitacao em...............: "
                + resultado.totalMeses
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        resultado.totalMeses));

        System.out.println(
                "Tempo economizado.........: "
                + mesesEconomizados
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        mesesEconomizados));

        System.out.println(
                "Juros projetados..........: "
                + Formatador.moeda(
                        resultado.jurosTotais));

        System.out.println(
                "Economia em juros.........: "
                + Formatador.moeda(
                        economiaJuros));

        System.out.printf(
                "Reducao dos juros.........: %.2f%%%n",
                percentualEconomia);

        System.out.println(
                "Quitacao estimada.........: "
                + Formatador.obterDataQuitacao(
                        resultado.totalMeses));

        System.out.println();
        System.out.println("----------------------------------------");
    }

    private void validarDados(
            Financiamento financiamento,
            ResultadoSimulacao semAmortizacao,
            double valorMaximoMensal) {

        if (financiamento == null) {

            throw new IllegalArgumentException(
                    "Financiamento invalido."
            );
        }

        if (semAmortizacao == null) {

            throw new IllegalArgumentException(
                    "Resultado do financiamento invalido."
            );
        }

        if (!Double.isFinite(
                valorMaximoMensal)
                || valorMaximoMensal <= 0) {

            throw new IllegalArgumentException(
                    "O valor mensal disponivel deve ser maior que zero."
            );
        }

        if (!Double.isFinite(
                financiamento.saldoDevedor)
                || financiamento.saldoDevedor <= 0) {

            throw new IllegalArgumentException(
                    "Saldo devedor invalido."
            );
        }

        if (financiamento.prazo <= 0) {

            throw new IllegalArgumentException(
                    "Prazo invalido."
            );
        }

        if (financiamento.sistemaAmortizacao == null) {

            throw new IllegalArgumentException(
                    "Sistema de amortizacao invalido."
            );
        }
    }

    private double arredondarCentavos(
            double valor) {

        return Math.round(
                valor * 100.0) / 100.0;
    }
}