/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

public class Parcela {

    public int numero;

    public double saldoInicial;

    public double juros;

    public double amortizacao;

    public double parcela;

    public double saldoFinal;

    public Parcela(
            int numero,
            double saldoInicial,
            double juros,
            double amortizacao,
            double parcela,
            double saldoFinal) {

        this.numero = numero;
        this.saldoInicial = saldoInicial;
        this.juros = juros;
        this.amortizacao = amortizacao;
        this.parcela = parcela;
        this.saldoFinal = saldoFinal;

    }

}