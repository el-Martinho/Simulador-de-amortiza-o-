/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

/**
 *
 * @author marti
 */
import java.text.NumberFormat;
import java.util.Locale;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;

public class Formatador {

    public static String moeda(double valor) {

        NumberFormat numero =
                NumberFormat.getNumberInstance(
                        new Locale("pt", "BR"));

        numero.setMinimumFractionDigits(2);
        numero.setMaximumFractionDigits(2);

        return "R$ " + numero.format(valor);
    }

    public static String formatarMeses(int meses) {

        if (meses <= 0) {

            return "0 meses";
        }

        int anos =
                meses / 12;

        int mesesRestantes =
                meses % 12;

        if (anos == 0) {

            if (meses == 1) {

                return "1 mes";
            }

            return meses
                    + " meses";
        }

        if (mesesRestantes == 0) {

            if (anos == 1) {

                return "1 ano";
            }

            return anos
                    + " anos";
        }

        String textoAnos;

        if (anos == 1) {

            textoAnos =
                    "1 ano";

        } else {

            textoAnos =
                    anos
                    + " anos";
        }

        String textoMeses;

        if (mesesRestantes == 1) {

            textoMeses =
                    "1 mes";

        } else {

            textoMeses =
                    mesesRestantes
                    + " meses";
        }

        return textoAnos
                + " e "
                + textoMeses;
    }

    public static String obterDataQuitacao(
            int quantidadeMeses) {

        YearMonth data =
                YearMonth.now()
                        .plusMonths(
                                quantidadeMeses);

        DateTimeFormatter formato =
                DateTimeFormatter.ofPattern(
                        "MM/yyyy");

        return data.format(
                formato);
    }
}