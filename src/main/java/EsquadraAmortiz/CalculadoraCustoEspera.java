/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

/**
 *
 * @author marti
 */
public class CalculadoraCustoEspera {

    private MotorAmortizacaoMensal motorMensal;

    public CalculadoraCustoEspera() {

        motorMensal =
                new MotorAmortizacaoMensal();
    }

    public ResultadoCustoEspera calcular(
            Financiamento financiamento,
            double extraMensal,
            int mesesEspera) {

        validarDados(
                financiamento,
                extraMensal,
                mesesEspera
        );

        ResultadoSimulacao semEstrategia =
                SimuladorAmortizacao.simularSemAmortizacao(
                        financiamento
                );

        if (mesesEspera
                >= semEstrategia.totalMeses) {

            throw new IllegalArgumentException(
                    "O periodo de espera deve ser menor que o prazo restante do financiamento."
            );
        }

        ResultadoSimulacao comInicioImediato =
                motorMensal.simularAteQuitar(
                        financiamento.copiar(),
                        extraMensal
                );

        double saldoDepoisEspera =
                obterSaldoDepoisEspera(
                        semEstrategia,
                        mesesEspera
                );

        double jurosDuranteEspera =
                calcularJurosDuranteEspera(
                        semEstrategia,
                        mesesEspera
                );

        int prazoRestante =
                financiamento.prazo
                - mesesEspera;

        if (prazoRestante <= 0) {

            throw new IllegalStateException(
                    "Nao existe prazo restante para iniciar a estrategia."
            );
        }

        Financiamento financiamentoDepoisEspera =
                new Financiamento(
                        financiamento.valorFinanciamento,
                        saldoDepoisEspera,
                        financiamento.jurosFinanciamento,
                        prazoRestante,
                        financiamento.sistemaAmortizacao
                );

        financiamentoDepoisEspera.valorAmortizacao =
                0;

        ResultadoSimulacao estrategiaDepoisEspera =
                motorMensal.simularAteQuitar(
                        financiamentoDepoisEspera,
                        extraMensal
                );

        double jurosTotaisDepoisEspera =
                jurosDuranteEspera
                + estrategiaDepoisEspera.jurosTotais;

        int prazoTotalDepoisEspera =
                mesesEspera
                + estrategiaDepoisEspera.totalMeses;

        double custoDaEspera =
                jurosTotaisDepoisEspera
                - comInicioImediato.jurosTotais;

        if (custoDaEspera < 0
                && Math.abs(custoDaEspera) < 0.01) {

            custoDaEspera =
                    0;
        }

        int mesesPerdidos =
                prazoTotalDepoisEspera
                - comInicioImediato.totalMeses;

        if (mesesPerdidos < 0) {

            mesesPerdidos =
                    0;
        }

        ResultadoCustoEspera resultado =
                new ResultadoCustoEspera();

        resultado.mesesEspera =
                mesesEspera;

        resultado.extraMensal =
                extraMensal;

        resultado.saldoInicial =
                financiamento.saldoDevedor;

        resultado.saldoDepoisEspera =
                saldoDepoisEspera;

        resultado.jurosDuranteEspera =
                jurosDuranteEspera;

        resultado.jurosComecandoAgora =
                comInicioImediato.jurosTotais;

        resultado.jurosComecandoDepois =
                jurosTotaisDepoisEspera;

        resultado.custoDaEspera =
                custoDaEspera;

        resultado.prazoComecandoAgora =
                comInicioImediato.totalMeses;

        resultado.prazoComecandoDepois =
                prazoTotalDepoisEspera;

        resultado.mesesPerdidos =
                mesesPerdidos;

        resultado.resultadoComecandoAgora =
                comInicioImediato;

        resultado.resultadoDepoisEspera =
                estrategiaDepoisEspera;

        return resultado;
    }

    private double obterSaldoDepoisEspera(
            ResultadoSimulacao semEstrategia,
            int mesesEspera) {

        Parcela parcela =
                semEstrategia.parcelas.get(
                        mesesEspera - 1
                );

        return parcela.saldoFinal;
    }

    private double calcularJurosDuranteEspera(
            ResultadoSimulacao semEstrategia,
            int mesesEspera) {

        double juros =
                0;

        for (int i = 0;
                i < mesesEspera;
                i++) {

            juros +=
                    semEstrategia.parcelas
                            .get(i)
                            .juros;
        }

        return juros;
    }

    private void validarDados(
            Financiamento financiamento,
            double extraMensal,
            int mesesEspera) {

        if (financiamento == null) {

            throw new IllegalArgumentException(
                    "Financiamento invalido."
            );
        }

        if (!Double.isFinite(
                extraMensal)
                || extraMensal <= 0) {

            throw new IllegalArgumentException(
                    "O valor extra mensal deve ser maior que zero."
            );
        }

        if (mesesEspera <= 0) {

            throw new IllegalArgumentException(
                    "O periodo de espera deve ser maior que zero."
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
                    "Prazo atual invalido."
            );
        }
    }
}