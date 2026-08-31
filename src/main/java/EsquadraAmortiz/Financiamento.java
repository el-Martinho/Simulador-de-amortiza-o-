/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

public class Financiamento {

    double valorFinanciamento;
    double saldoDevedor;
    double jurosFinanciamento;
    int prazo;
    String sistemaAmortizacao;
    double valorAmortizacao;
    String tipoFinanciamento;

    public Financiamento(
            double valorFinanciamento,
            double saldoDevedor,
            double jurosFinanciamento,
            int prazo,
            String sistemaAmortizacao) {

        this.valorFinanciamento = valorFinanciamento;
        this.saldoDevedor = saldoDevedor;
        this.jurosFinanciamento = jurosFinanciamento;
        this.prazo = prazo;
        this.sistemaAmortizacao = sistemaAmortizacao;
        this.valorAmortizacao = 0;
        this.tipoFinanciamento = "OUTRO";
    }

    public Financiamento(
            double valorFinanciamento,
            double saldoDevedor,
            double jurosFinanciamento,
            int prazo,
            String sistemaAmortizacao,
            String tipoFinanciamento) {

        this.valorFinanciamento = valorFinanciamento;
        this.saldoDevedor = saldoDevedor;
        this.jurosFinanciamento = jurosFinanciamento;
        this.prazo = prazo;
        this.sistemaAmortizacao = sistemaAmortizacao;
        this.valorAmortizacao = 0;
        this.tipoFinanciamento = tipoFinanciamento;
    }

    public Financiamento copiar() {

        Financiamento copia =
                new Financiamento(
                        this.valorFinanciamento,
                        this.saldoDevedor,
                        this.jurosFinanciamento,
                        this.prazo,
                        this.sistemaAmortizacao,
                        this.tipoFinanciamento
                );

        copia.valorAmortizacao =
                this.valorAmortizacao;

        return copia;
    }
}