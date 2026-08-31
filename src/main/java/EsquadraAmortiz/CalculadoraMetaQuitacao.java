/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

/**
 *
 * @author marti
 */
public class CalculadoraMetaQuitacao {

    private MotorAmortizacaoMensal motorMensal;

    public CalculadoraMetaQuitacao() {

        motorMensal =
                new MotorAmortizacaoMensal();
    }

    public double calcularExtraMensalNecessario(
            Financiamento financiamento,
            int prazoDesejadoMeses) {

        validarDados(
                financiamento,
                prazoDesejadoMeses);

        ResultadoSimulacao semExtra =
                simularSemExtra(
                        financiamento);

        if (semExtra.totalMeses
                <= prazoDesejadoMeses) {

            return 0;
        }

        double minimo =
                0;

        double maximo =
                financiamento.saldoDevedor;

        double melhorValor =
                maximo;

        int limiteIteracoes =
                100;

        double precisao =
                0.01;

        for (int i = 0;
                i < limiteIteracoes;
                i++) {

            double meio =
                    (minimo + maximo) / 2;

            if (meio <= 0) {

                minimo =
                        meio;

                continue;
            }

            ResultadoSimulacao resultado;

            try {

                resultado =
                        motorMensal.simularAteQuitar(
                                financiamento,
                                meio
                        );

            } catch (IllegalStateException erro) {

                minimo =
                        meio;

                continue;
            }

            if (resultado.totalMeses
                    <= prazoDesejadoMeses) {

                melhorValor =
                        meio;

                maximo =
                        meio;

            } else {

                minimo =
                        meio;
            }

            if ((maximo - minimo)
                    <= precisao) {

                break;
            }
        }

        return arredondarCentavos(
                melhorValor);
    }

    public ResultadoSimulacao simularMeta(
            Financiamento financiamento,
            int prazoDesejadoMeses) {

        double extraMensal =
                calcularExtraMensalNecessario(
                        financiamento,
                        prazoDesejadoMeses);

        if (extraMensal <= 0) {

            return simularSemExtra(
                    financiamento);
        }

        return motorMensal.simularAteQuitar(
                financiamento,
                extraMensal
        );
    }

    public boolean metaJaAtendida(
            Financiamento financiamento,
            int prazoDesejadoMeses) {

        validarDados(
                financiamento,
                prazoDesejadoMeses);

        ResultadoSimulacao resultado =
                simularSemExtra(
                        financiamento);

        return resultado.totalMeses
                <= prazoDesejadoMeses;
    }

    private ResultadoSimulacao simularSemExtra(
            Financiamento financiamento) {

        MotorSimulacao motor =
                new MotorSimulacao();

        if (financiamento
                .sistemaAmortizacao
                .equalsIgnoreCase("PRICE")) {

            return motor.simularPrice(
                    financiamento);
        }

        if (financiamento
                .sistemaAmortizacao
                .equalsIgnoreCase("SAC")) {

            return motor.simularSac(
                    financiamento);
        }

        if (financiamento
                .sistemaAmortizacao
                .equalsIgnoreCase("SACRE")) {

            return motor.simularSacre(
                    financiamento);
        }

        throw new IllegalArgumentException(
                "Sistema de amortizacao invalido."
        );
    }

    private void validarDados(
            Financiamento financiamento,
            int prazoDesejadoMeses) {

        if (financiamento == null) {

            throw new IllegalArgumentException(
                    "Financiamento invalido."
            );
        }

        if (prazoDesejadoMeses <= 0) {

            throw new IllegalArgumentException(
                    "O prazo desejado deve ser maior que zero."
            );
        }

        if (financiamento.saldoDevedor <= 0
                || !Double.isFinite(
                        financiamento.saldoDevedor)) {

            throw new IllegalArgumentException(
                    "Saldo devedor invalido."
            );
        }

        if (financiamento.prazo <= 0) {

            throw new IllegalArgumentException(
                    "Prazo atual invalido."
            );
        }

        if (financiamento.jurosFinanciamento < 0
                || !Double.isFinite(
                        financiamento
                                .jurosFinanciamento)) {

            throw new IllegalArgumentException(
                    "Taxa de juros invalida."
            );
        }
    }

    private double arredondarCentavos(
            double valor) {

        return Math.ceil(
                valor * 100.0) / 100.0;
    }
}