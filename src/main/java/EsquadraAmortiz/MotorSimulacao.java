/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;
public class MotorSimulacao {

    public int calcularMesesRestantes(
            Financiamento financiamento,
            double parcela) {

        double saldoDevedor =
                financiamento.saldoDevedor;

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        int meses = 0;

        while (saldoDevedor > 0) {

            double jurosMes =
                    saldoDevedor * jurosMensal;

            if (parcela <= jurosMes) {
                return -1;
            }

            saldoDevedor += jurosMes;
            saldoDevedor -= parcela;

            if (saldoDevedor < 0) {
                saldoDevedor = 0;
            }

            meses++;
        }

        return meses;
    }

    public ResultadoSimulacao simularPrice(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        Calculadora calculadora =
                new Calculadora();

        double parcela =
                calculadora.calcularParcelaPrice(
                        saldo,
                        financiamento.jurosFinanciamento,
                        financiamento.prazo
                );

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        double totalJuros = 0;
        double totalPago = 0;

        int numeroParcela = 1;

        while (saldo > 0
                && numeroParcela <= financiamento.prazo) {

            double saldoInicial = saldo;

            double juros =
                    saldo * jurosMensal;

            double parcelaAtual = parcela;

            if (parcelaAtual > saldo + juros) {
                parcelaAtual = saldo + juros;
            }

            double amortizacao =
                    parcelaAtual - juros;

            saldo -= amortizacao;

            if (saldo < 0) {
                saldo = 0;
            }

            Parcela p =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacao,
                            parcelaAtual,
                            saldo
                    );

            resultado.parcelas.add(p);

            totalJuros += juros;
            totalPago += parcelaAtual;

            numeroParcela++;
        }

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.saldoFinal =
                saldo;

        resultado.parcelaInicial =
                resultado.parcelas.get(0).parcela;

        resultado.parcelaFinal =
                resultado.parcelas
                        .get(resultado.parcelas.size() - 1)
                        .parcela;

        return resultado;
    }

    public ResultadoSimulacao simularPriceReducaoPrazo(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldoOriginal =
                financiamento.saldoDevedor;

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        Calculadora calculadora =
                new Calculadora();

        double parcelaOriginal =
                calculadora.calcularParcelaPrice(
                        saldoOriginal,
                        financiamento.jurosFinanciamento,
                        financiamento.prazo
                );

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        double totalJuros = 0;
        double totalPago = 0;

        int numeroParcela = 1;

        while (saldo > 0) {

            double saldoInicial = saldo;

            double juros =
                    saldo * jurosMensal;

            double parcelaAtual =
                    parcelaOriginal;

            if (parcelaAtual > saldo + juros) {
                parcelaAtual = saldo + juros;
            }

            double amortizacao =
                    parcelaAtual - juros;

            saldo -= amortizacao;

            if (saldo < 0) {
                saldo = 0;
            }

            Parcela p =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacao,
                            parcelaAtual,
                            saldo
                    );

            resultado.parcelas.add(p);

            totalJuros += juros;
            totalPago += parcelaAtual;

            numeroParcela++;
        }

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.saldoFinal =
                saldo;

        resultado.parcelaInicial =
                resultado.parcelas.get(0).parcela;

        resultado.parcelaFinal =
                resultado.parcelas
                        .get(resultado.parcelas.size() - 1)
                        .parcela;

        return resultado;
    }

    public ResultadoSimulacao simularSac(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        double amortizacao =
                saldo / financiamento.prazo;

        double totalPago = 0;
        double jurosTotais = 0;

        for (int i = 1;
                i <= financiamento.prazo;
                i++) {

            double saldoInicial = saldo;

            double juros =
                    saldo * jurosMensal;

            double amortizacaoAtual =
                    amortizacao;

            if (amortizacaoAtual > saldo) {
                amortizacaoAtual = saldo;
            }

            double parcela =
                    amortizacaoAtual + juros;

            saldo -= amortizacaoAtual;

            if (saldo < 0) {
                saldo = 0;
            }

            Parcela parcelaAtual =
                    new Parcela(
                            i,
                            saldoInicial,
                            juros,
                            amortizacaoAtual,
                            parcela,
                            saldo
                    );

            resultado.parcelas.add(
                    parcelaAtual);

            totalPago += parcela;
            jurosTotais += juros;
        }

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.jurosTotais =
                jurosTotais;

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.saldoFinal =
                saldo;

        resultado.parcelaInicial =
                resultado.parcelas
                        .get(0).parcela;

        resultado.parcelaFinal =
                resultado.parcelas
                        .get(resultado.parcelas.size() - 1)
                        .parcela;

        return resultado;
    }

    public ResultadoSimulacao simularSacReducaoPrazo(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldoOriginal =
                financiamento.saldoDevedor;

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        double amortizacaoOriginal =
                saldoOriginal
                / financiamento.prazo;

        double totalPago = 0;
        double totalJuros = 0;

        int numeroParcela = 1;

        while (saldo > 0) {

            double saldoInicial = saldo;

            double juros =
                    saldo * jurosMensal;

            double amortizacaoAtual =
                    amortizacaoOriginal;

            if (amortizacaoAtual > saldo) {
                amortizacaoAtual = saldo;
            }

            double parcela =
                    amortizacaoAtual + juros;

            saldo -= amortizacaoAtual;

            if (saldo < 0) {
                saldo = 0;
            }

            Parcela parcelaAtual =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacaoAtual,
                            parcela,
                            saldo
                    );

            resultado.parcelas.add(
                    parcelaAtual);

            totalJuros += juros;
            totalPago += parcela;

            numeroParcela++;
        }

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.saldoFinal =
                saldo;

        resultado.parcelaInicial =
                resultado.parcelas
                        .get(0).parcela;

        resultado.parcelaFinal =
                resultado.parcelas
                        .get(resultado.parcelas.size() - 1)
                        .parcela;

        return resultado;
    }

    public ResultadoSimulacao simularSacre(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        Calculadora calculadora =
                new Calculadora();

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        int prazoTotal =
                financiamento.prazo;

        int numeroParcela = 1;

        double totalJuros = 0;
        double totalPago = 0;

        while (saldo > 0
                && numeroParcela <= prazoTotal) {

            int mesesRestantes =
                    prazoTotal
                    - numeroParcela
                    + 1;

            double parcelaBloco =
                    calculadora.calcularParcelaPrice(
                            saldo,
                            financiamento.jurosFinanciamento,
                            mesesRestantes
                    );

            int mesesBloco =
                    Math.min(
                            12,
                            mesesRestantes);

            for (int i = 0;
                    i < mesesBloco
                    && saldo > 0;
                    i++) {

                double saldoInicial =
                        saldo;

                double juros =
                        saldo * jurosMensal;

                double valorParcela =
                        parcelaBloco;

                if (valorParcela > saldo + juros) {
                    valorParcela =
                            saldo + juros;
                }

                double amortizacao =
                        valorParcela - juros;

                if (amortizacao > saldo) {
                    amortizacao = saldo;
                }

                if (amortizacao <= 0) {
                    break;
                }

                saldo -= amortizacao;

                if (saldo < 0) {
                    saldo = 0;
                }

                Parcela parcela =
                        new Parcela(
                                numeroParcela,
                                saldoInicial,
                                juros,
                                amortizacao,
                                valorParcela,
                                saldo
                        );

                resultado.parcelas.add(
                        parcela);

                totalJuros += juros;
                totalPago += valorParcela;

                numeroParcela++;
            }
        }

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.saldoFinal =
                saldo;

        if (!resultado.parcelas.isEmpty()) {

            resultado.parcelaInicial =
                    resultado.parcelas
                            .get(0).parcela;

            resultado.parcelaFinal =
                    resultado.parcelas
                            .get(resultado.parcelas.size() - 1)
                            .parcela;

        } else {

            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;
        }

        return resultado;
    }

    public ResultadoSimulacao simularSacreReducaoPrazo(
            Financiamento financiamento) {

        ResultadoSimulacao resultado =
                new ResultadoSimulacao();

        double saldoOriginal =
                financiamento.saldoDevedor;

        double saldo =
                financiamento.saldoDevedor
                - financiamento.valorAmortizacao;

        if (saldo < 0) {
            saldo = 0;
        }

        if (saldo == 0) {

            resultado.totalMeses = 0;
            resultado.jurosTotais = 0;
            resultado.totalPago =
                    financiamento.valorAmortizacao;
            resultado.saldoFinal = 0;
            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;

            return resultado;
        }

        Calculadora calculadora =
                new Calculadora();

        double jurosMensal =
                (financiamento.jurosFinanciamento / 100) / 12;

        double parcelaReferencia =
                calculadora.calcularParcelaPrice(
                        saldoOriginal,
                        financiamento.jurosFinanciamento,
                        financiamento.prazo
                );

        int numeroParcela = 1;

        double totalJuros = 0;
        double totalPago = 0;

        int limiteSeguranca =
                financiamento.prazo * 2;

        while (saldo > 0
                && numeroParcela <= limiteSeguranca) {

            double saldoInicial =
                    saldo;

            double juros =
                    saldo * jurosMensal;

            double valorParcela =
                    parcelaReferencia;

            if (valorParcela > saldo + juros) {
                valorParcela =
                        saldo + juros;
            }

            double amortizacao =
                    valorParcela - juros;

            if (amortizacao > saldo) {
                amortizacao = saldo;
            }

            if (amortizacao <= 0) {
                break;
            }

            saldo -= amortizacao;

            if (saldo < 0) {
                saldo = 0;
            }

            Parcela parcela =
                    new Parcela(
                            numeroParcela,
                            saldoInicial,
                            juros,
                            amortizacao,
                            valorParcela,
                            saldo
                    );

            resultado.parcelas.add(
                    parcela);

            totalJuros += juros;
            totalPago += valorParcela;

            numeroParcela++;
        }

        resultado.totalMeses =
                resultado.parcelas.size();

        resultado.jurosTotais =
                totalJuros;

        resultado.totalPago =
                totalPago
                + financiamento.valorAmortizacao;

        resultado.saldoFinal =
                saldo;

        if (!resultado.parcelas.isEmpty()) {

            resultado.parcelaInicial =
                    resultado.parcelas
                            .get(0).parcela;

            resultado.parcelaFinal =
                    resultado.parcelas
                            .get(resultado.parcelas.size() - 1)
                            .parcela;

        } else {

            resultado.parcelaInicial = 0;
            resultado.parcelaFinal = 0;
        }

        return resultado;
    }
}