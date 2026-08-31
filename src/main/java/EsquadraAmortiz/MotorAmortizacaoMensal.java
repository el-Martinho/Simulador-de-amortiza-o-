/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

/**
 *
 * @author marti
 */
public class MotorAmortizacaoMensal {

    private Calculadora calculadora;

    public MotorAmortizacaoMensal() {

        calculadora =
                new Calculadora();
    }

    public ResultadoSimulacao simularAteQuitar(
            Financiamento financiamento,
            double amortizacaoExtraMensal) {

        validarExtraMensal(
                amortizacaoExtraMensal);

        return simular(
                financiamento,
                amortizacaoExtraMensal,
                0,
                true
        );
    }

    public ResultadoSimulacao simularDuranteMeses(
            Financiamento financiamento,
            double amortizacaoExtraMensal,
            int mesesComExtra) {

        validarExtraMensal(
                amortizacaoExtraMensal);

        if (mesesComExtra <= 0) {

            throw new IllegalArgumentException(
                    "A quantidade de meses deve ser maior que zero."
            );
        }

        return simular(
                financiamento,
                amortizacaoExtraMensal,
                mesesComExtra,
                false
        );
    }

    private ResultadoSimulacao simular(
            Financiamento financiamento,
            double extraMensal,
            int mesesComExtra,
            boolean extraAteQuitar) {

        String sistema =
                financiamento
                        .sistemaAmortizacao
                        .toUpperCase();

        if (sistema.equals("PRICE")) {

            return simularPrice(
                    financiamento,
                    extraMensal,
                    mesesComExtra,
                    extraAteQuitar
            );
        }

        if (sistema.equals("SAC")) {

            return simularSac(
                    financiamento,
                    extraMensal,
                    mesesComExtra,
                    extraAteQuitar
            );
        }

        if (sistema.equals("SACRE")) {

            return simularSacre(
                    financiamento,
                    extraMensal,
                    mesesComExtra,
                    extraAteQuitar
            );
        }

        throw new IllegalArgumentException(
                "Sistema de amortizacao invalido."
        );
    }

    private ResultadoSimulacao simularPrice(
            Financiamento financiamento,
            double extraMensal,
            int mesesComExtra,
            boolean extraAteQuitar) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldoOriginal =
                financiamento.saldoDevedor;

        double saldo =
                saldoOriginal
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            return gerarResultadoQuitado(
                    financiamento.valorAmortizacao
            );
        }

        double parcelaNormal =
                calculadora.calcularParcelaPrice(
                        saldoOriginal,
                        financiamento.jurosFinanciamento,
                        financiamento.prazo
                );

        double jurosMensal =
                calculadora.calcularJurosMensal(
                        financiamento.jurosFinanciamento
                );

        double totalJuros = 0;
        double totalPago = 0;

        int numeroParcela = 1;

        int limiteSeguranca =
                Math.max(
                        financiamento.prazo * 3,
                        1200
                );

        while (saldo > 0
                && numeroParcela <= limiteSeguranca) {

            double saldoInicial =
                    saldo;

            double juros =
                    saldo * jurosMensal;

            double amortizacaoNormal =
                    parcelaNormal - juros;

            if (amortizacaoNormal <= 0) {

                throw new IllegalStateException(
                        "A parcela nao e suficiente para reduzir o saldo devedor."
                );
            }

            if (amortizacaoNormal > saldo) {

                amortizacaoNormal =
                        saldo;
            }

            double saldoDepoisParcela =
                    saldo - amortizacaoNormal;

            double extraAplicado =
                    calcularExtraAplicado(
                            numeroParcela,
                            saldoDepoisParcela,
                            extraMensal,
                            mesesComExtra,
                            extraAteQuitar
                    );

            double amortizacaoTotal =
                    amortizacaoNormal
                    + extraAplicado;

            double pagamentoMes =
                    juros
                    + amortizacaoNormal
                    + extraAplicado;

            saldo -=
                    amortizacaoTotal;

            if (saldo < 0.000001) {

                saldo = 0;
            }

            Parcela parcela =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacaoTotal,
                            pagamentoMes,
                            saldo
                    );

            resultado.parcelas.add(
                    parcela);

            totalJuros +=
                    juros;

            totalPago +=
                    pagamentoMes;

            numeroParcela++;
        }

        validarQuitacao(
                saldo,
                limiteSeguranca
        );

        preencherResultado(
                resultado,
                saldo,
                totalJuros,
                totalPago
                + financiamento.valorAmortizacao
        );

        return resultado;
    }

    private ResultadoSimulacao simularSac(
            Financiamento financiamento,
            double extraMensal,
            int mesesComExtra,
            boolean extraAteQuitar) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldoOriginal =
                financiamento.saldoDevedor;

        double saldo =
                saldoOriginal
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            return gerarResultadoQuitado(
                    financiamento.valorAmortizacao
            );
        }

        double amortizacaoNormal =
                saldoOriginal
                / financiamento.prazo;

        double jurosMensal =
                calculadora.calcularJurosMensal(
                        financiamento.jurosFinanciamento
                );

        double totalJuros = 0;
        double totalPago = 0;

        int numeroParcela = 1;

        int limiteSeguranca =
                Math.max(
                        financiamento.prazo * 3,
                        1200
                );

        while (saldo > 0
                && numeroParcela <= limiteSeguranca) {

            double saldoInicial =
                    saldo;

            double juros =
                    saldo
                    * jurosMensal;

            double amortizacaoAtual =
                    Math.min(
                            amortizacaoNormal,
                            saldo
                    );

            double saldoDepoisParcela =
                    saldo
                    - amortizacaoAtual;

            double extraAplicado =
                    calcularExtraAplicado(
                            numeroParcela,
                            saldoDepoisParcela,
                            extraMensal,
                            mesesComExtra,
                            extraAteQuitar
                    );

            double amortizacaoTotal =
                    amortizacaoAtual
                    + extraAplicado;

            double pagamentoMes =
                    juros
                    + amortizacaoAtual
                    + extraAplicado;

            saldo -=
                    amortizacaoTotal;

            if (saldo < 0.000001) {

                saldo = 0;
            }

            Parcela parcela =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacaoTotal,
                            pagamentoMes,
                            saldo
                    );

            resultado.parcelas.add(
                    parcela);

            totalJuros +=
                    juros;

            totalPago +=
                    pagamentoMes;

            numeroParcela++;
        }

        validarQuitacao(
                saldo,
                limiteSeguranca
        );

        preencherResultado(
                resultado,
                saldo,
                totalJuros,
                totalPago
                + financiamento.valorAmortizacao
        );

        return resultado;
    }

    private ResultadoSimulacao simularSacre(
            Financiamento financiamento,
            double extraMensal,
            int mesesComExtra,
            boolean extraAteQuitar) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            return gerarResultadoQuitado(
                    financiamento.valorAmortizacao
            );
        }

        double jurosMensal =
                calculadora.calcularJurosMensal(
                        financiamento.jurosFinanciamento
                );

        double totalJuros = 0;
        double totalPago = 0;

        int numeroParcela = 1;

        int limiteSeguranca =
                Math.max(
                        financiamento.prazo * 3,
                        1200
                );

        double parcelaBloco = 0;

        while (saldo > 0
                && numeroParcela <= limiteSeguranca) {

            int mesesRestantes =
                    Math.max(
                            1,
                            financiamento.prazo
                            - numeroParcela
                            + 1
                    );

            if (numeroParcela == 1
                    || (numeroParcela - 1) % 12 == 0) {

                parcelaBloco =
                        calculadora.calcularParcelaPrice(
                                saldo,
                                financiamento.jurosFinanciamento,
                                mesesRestantes
                        );
            }

            double saldoInicial =
                    saldo;

            double juros =
                    saldo
                    * jurosMensal;

            double amortizacaoNormal =
                    parcelaBloco
                    - juros;

            if (amortizacaoNormal <= 0) {

                throw new IllegalStateException(
                        "A parcela estimada do SACRE nao reduz o saldo devedor."
                );
            }

            if (amortizacaoNormal > saldo) {

                amortizacaoNormal =
                        saldo;
            }

            double saldoDepoisParcela =
                    saldo
                    - amortizacaoNormal;

            double extraAplicado =
                    calcularExtraAplicado(
                            numeroParcela,
                            saldoDepoisParcela,
                            extraMensal,
                            mesesComExtra,
                            extraAteQuitar
                    );

            double amortizacaoTotal =
                    amortizacaoNormal
                    + extraAplicado;

            double pagamentoMes =
                    juros
                    + amortizacaoNormal
                    + extraAplicado;

            saldo -=
                    amortizacaoTotal;

            if (saldo < 0.000001) {

                saldo = 0;
            }

            Parcela parcela =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacaoTotal,
                            pagamentoMes,
                            saldo
                    );

            resultado.parcelas.add(
                    parcela);

            totalJuros +=
                    juros;

            totalPago +=
                    pagamentoMes;

            numeroParcela++;
        }

        validarQuitacao(
                saldo,
                limiteSeguranca
        );

        preencherResultado(
                resultado,
                saldo,
                totalJuros,
                totalPago
                + financiamento.valorAmortizacao
        );

        return resultado;
    }

    private double calcularExtraAplicado(
            int numeroParcela,
            double saldoDepoisParcela,
            double extraMensal,
            int mesesComExtra,
            boolean extraAteQuitar) {

        boolean deveAplicarExtra;

        if (extraAteQuitar) {

            deveAplicarExtra =
                    true;

        } else {

            deveAplicarExtra =
                    numeroParcela <= mesesComExtra;
        }

        if (!deveAplicarExtra) {

            return 0;
        }

        return Math.min(
                extraMensal,
                saldoDepoisParcela
        );
    }

    private void validarExtraMensal(
            double amortizacaoExtraMensal) {

        if (!Double.isFinite(
                amortizacaoExtraMensal)
                || amortizacaoExtraMensal <= 0) {

            throw new IllegalArgumentException(
                    "A amortizacao extra mensal deve ser maior que zero."
            );
        }
    }

    private ResultadoSimulacao gerarResultadoQuitado(
            double amortizacaoInicial) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        resultado.totalMeses = 0;
        resultado.jurosTotais = 0;

        resultado.totalPago =
                amortizacaoInicial;

        resultado.saldoFinal = 0;
        resultado.parcelaInicial = 0;
        resultado.parcelaFinal = 0;

        return resultado;
    }

    private void preencherResultado(
            ResultadoSimulacao resultado,
            double saldo,
            double totalJuros,
            double totalPago) {

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago;

        resultado.saldoFinal =
                saldo;

        if (!resultado.parcelas.isEmpty()) {

            resultado.parcelaInicial =
                    resultado.parcelas
                            .get(0)
                            .parcela;

            resultado.parcelaFinal =
                    resultado.parcelas
                            .get(
                                    resultado.parcelas.size()
                                    - 1
                            )
                            .parcela;
        }
    }

    private void validarQuitacao(
            double saldo,
            int limiteSeguranca) {

        if (saldo > 0.000001) {

            throw new IllegalStateException(
                    "Nao foi possivel concluir a simulacao dentro do limite de "
                    + limiteSeguranca
                    + " meses."
            );
        }
    }
}