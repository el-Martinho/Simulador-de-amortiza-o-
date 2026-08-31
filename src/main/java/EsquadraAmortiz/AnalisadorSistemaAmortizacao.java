package EsquadraAmortiz;

public class AnalisadorSistemaAmortizacao {

    private Calculadora calculadora;

    public AnalisadorSistemaAmortizacao() {

        calculadora =
                new Calculadora();
    }

    public ResultadoAnaliseSistema analisar(
            Financiamento financiamento,
            double parcelaInformada) {

        validarDados(
                financiamento,
                parcelaInformada
        );

        ResultadoAnaliseSistema resultado =
                new ResultadoAnaliseSistema();

        resultado.parcelaInformada =
                parcelaInformada;

        double parcelaPrice =
                calculadora.calcularParcelaPrice(
                        financiamento.saldoDevedor,
                        financiamento.jurosFinanciamento,
                        financiamento.prazo
                );

        double jurosMensal =
                calculadora.calcularJurosMensal(
                        financiamento.jurosFinanciamento
                );

        double amortizacaoSac =
                financiamento.saldoDevedor
                / financiamento.prazo;

        double jurosPrimeiraParcelaSac =
                financiamento.saldoDevedor
                * jurosMensal;

        double parcelaSac =
                amortizacaoSac
                + jurosPrimeiraParcelaSac;

        resultado.parcelaPriceEstimada =
                parcelaPrice;

        resultado.parcelaSacEstimada =
                parcelaSac;

        resultado.diferencaPrice =
                Math.abs(
                        parcelaInformada
                        - parcelaPrice);

        resultado.diferencaSac =
                Math.abs(
                        parcelaInformada
                        - parcelaSac);

        resultado.informacaoSuficiente =
                true;

        if (resultado.diferencaPrice
                < resultado.diferencaSac) {

            resultado.sistemaMaisProximo =
                    "PRICE";

        } else if (resultado.diferencaSac
                < resultado.diferencaPrice) {

            resultado.sistemaMaisProximo =
                    "SAC";

        } else {

            resultado.sistemaMaisProximo =
                    "INDETERMINADO";
        }

        return resultado;
    }

    private void validarDados(
            Financiamento financiamento,
            double parcelaInformada) {

        if (financiamento == null) {

            throw new IllegalArgumentException(
                    "Financiamento invalido."
            );
        }

        if (!Double.isFinite(
                parcelaInformada)
                || parcelaInformada <= 0) {

            throw new IllegalArgumentException(
                    "O valor da parcela deve ser maior que zero."
            );
        }

        if (!Double.isFinite(
                financiamento.saldoDevedor)
                || financiamento.saldoDevedor <= 0) {

            throw new IllegalArgumentException(
                    "Saldo devedor invalido."
            );
        }

        if (!Double.isFinite(
                financiamento.jurosFinanciamento)
                || financiamento.jurosFinanciamento < 0) {

            throw new IllegalArgumentException(
                    "Taxa de juros invalida."
            );
        }

        if (financiamento.prazo <= 0) {

            throw new IllegalArgumentException(
                    "Prazo invalido."
            );
        }
    }
}