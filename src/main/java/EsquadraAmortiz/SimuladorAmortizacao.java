/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

public class SimuladorAmortizacao {

    public static ResultadoSimulacao simularSemAmortizacao(
            Financiamento financiamento) {

        MotorSimulacao motor =
                new MotorSimulacao();

        if (financiamento
                .sistemaAmortizacao
                .equals("PRICE")) {

            return motor.simularPrice(
                    financiamento);
        }

        if (financiamento
                .sistemaAmortizacao
                .equals("SAC")) {

            return motor.simularSac(
                    financiamento);
        }

        return motor.simularSacre(
                financiamento);
    }

    public static ResultadoSimulacao simularAmortizacaoUnica(
            Financiamento financiamento,
            int opcaoAmortizacao) {

        MotorSimulacao motor =
                new MotorSimulacao();

        if (financiamento
                .sistemaAmortizacao
                .equals("PRICE")) {

            if (opcaoAmortizacao == 1) {

                return motor.simularPrice(
                        financiamento);
            }

            return motor.simularPriceReducaoPrazo(
                    financiamento);
        }

        if (financiamento
                .sistemaAmortizacao
                .equals("SAC")) {

            if (opcaoAmortizacao == 1) {

                return motor.simularSac(
                        financiamento);
            }

            return motor.simularSacReducaoPrazo(
                    financiamento);
        }

        if (opcaoAmortizacao == 1) {

            return motor.simularSacre(
                    financiamento);
        }

        return motor.simularSacreReducaoPrazo(
                financiamento);
    }

    public static void main(String[] args) {

        MenuPrincipal menu =
                new MenuPrincipal();

        menu.iniciar();
    }
}