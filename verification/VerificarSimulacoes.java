package EsquadraAmortiz;

/** Verificações independentes de bibliotecas: execute conforme o README. */
public class VerificarSimulacoes {
    public static void main(String[] args) {
        for (String sistema : new String[]{"PRICE", "SAC", "SACRE"}) {
            Financiamento f = new Financiamento(12000, 12000, 12, 24, sistema);
            ResultadoSimulacao base = SimuladorAmortizacao.simularSemAmortizacao(f);
            ResultadoSimulacao extra = new MotorAmortizacaoMensal().simularAteQuitar(f, 300);
            verificarSaldo(base, 12000);
            verificarSaldo(extra, 12000);
            exigir(extra.totalMeses < base.totalMeses, sistema + ": extra deve reduzir prazo");
            exigir(extra.jurosTotais < base.jurosTotais, sistema + ": extra deve reduzir juros");
            ResultadoSimulacao semJuros = SimuladorAmortizacao.simularSemAmortizacao(
                    new Financiamento(12000, 12000, 0, 24, sistema));
            verificarSaldo(semJuros, 12000);
            exigir(Math.abs(semJuros.jurosTotais) < 0.0001, "Juros zero");
            exigir(semJuros.totalMeses == 24, "Prazo com juros zero");
            System.out.println("OK: " + sistema + " (saldo, pagamentos, extras e juros zero)");
        }
        try {
            new MotorAmortizacaoMensal().simularAteQuitar(
                    new Financiamento(12000, 12000, 12, 24, "PRICE"), -1);
            throw new AssertionError("Extra negativo deveria ser rejeitado");
        } catch (IllegalArgumentException esperado) {
            System.out.println("OK: extra negativo rejeitado");
        }
    }

    private static void verificarSaldo(ResultadoSimulacao r, double principal) {
        exigir(!r.parcelas.isEmpty(), "Parcelas ausentes");
        exigir(Math.abs(r.saldoFinal) < 0.0001, "Saldo final deve ser zero");
        double amortizado = 0;
        double pago = 0;
        for (Parcela p : r.parcelas) {
            exigir(Double.isFinite(p.parcela), "Parcela deve ser finita");
            exigir(p.saldoFinal >= 0, "Saldo nao deve ser negativo");
            exigir(Math.abs(p.saldoInicial - p.amortizacao - p.saldoFinal) < 0.0001,
                    "Conservacao do saldo mensal");
            amortizado += p.amortizacao;
            pago += p.parcela;
        }
        exigir(Math.abs(amortizado - principal) < 0.01, "Principal amortizado");
        exigir(Math.abs(pago - r.totalPago) < 0.01, "Soma dos pagamentos");
        exigir(Math.abs(r.totalPago - principal - r.jurosTotais) < 0.01,
                "Total deve ser principal mais juros");
    }

    private static void exigir(boolean condicao, String mensagem) {
        if (!condicao) throw new AssertionError(mensagem);
    }
}
