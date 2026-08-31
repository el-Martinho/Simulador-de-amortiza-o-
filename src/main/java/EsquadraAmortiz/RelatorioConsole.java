package EsquadraAmortiz;

public class RelatorioConsole {

    public void exibirMetaQuitacao(
            Financiamento financiamento,
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao resultadoMeta,
            double extraMensal,
            int prazoDesejadoMeses,
            String tipoFinanciamento) {

        double economiaJuros
                = semAmortizacao.jurosTotais
                - resultadoMeta.jurosTotais;

        if (economiaJuros < 0) {
            economiaJuros = 0;
        }

        int mesesEconomizados
                = semAmortizacao.totalMeses
                - resultadoMeta.totalMeses;

        if (mesesEconomizados < 0) {
            mesesEconomizados = 0;
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("           META DE QUITACAO");
        System.out.println("========================================");

        System.out.println(
                "Tipo.....................: "
                + tipoFinanciamento);

        System.out.println(
                "Sistema..................: "
                + financiamento.sistemaAmortizacao);

        avisoSacre(
                financiamento.sistemaAmortizacao);

        System.out.println();

        System.out.println(
                "Saldo devedor atual.......: "
                + Formatador.moeda(
                        financiamento.saldoDevedor));

        System.out.println(
                "Prazo atual...............: "
                + semAmortizacao.totalMeses
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        semAmortizacao.totalMeses));

        System.out.println();

        System.out.println(
                "Meta desejada.............: "
                + prazoDesejadoMeses
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        prazoDesejadoMeses));

        System.out.println();

        System.out.println(
                "Extra mensal necessario...: "
                + Formatador.moeda(
                        extraMensal));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("RESULTADO DA ESTRATEGIA");
        System.out.println("----------------------------------------");

        System.out.println(
                "Quitacao estimada em......: "
                + resultadoMeta.totalMeses
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        resultadoMeta.totalMeses));

        System.out.println(
                "Data estimada.............: "
                + Formatador.obterDataQuitacao(
                        resultadoMeta.totalMeses));

        System.out.println(
                "Tempo economizado.........: "
                + Formatador.formatarMeses(
                        mesesEconomizados));

        System.out.println();

        System.out.println(
                "Juros sem estrategia......: "
                + Formatador.moeda(
                        semAmortizacao.jurosTotais));

        System.out.println(
                "Juros com estrategia......: "
                + Formatador.moeda(
                        resultadoMeta.jurosTotais));

        System.out.println(
                "Economia estimada.........: "
                + Formatador.moeda(
                        economiaJuros));

        System.out.println();

        System.out.println("========================================");
        System.out.println("CONCLUSAO");
        System.out.println("========================================");

        System.out.println(
                "Para atingir sua meta de quitacao em");

        System.out.println(
                Formatador.formatarMeses(
                        prazoDesejadoMeses)
                + ", a amortizacao extra mensal");

        System.out.println(
                "estimada e de "
                + Formatador.moeda(extraMensal)
                + ".");

        System.out.println();

        System.out.println(
                "Mantendo essa estrategia, a quitacao");

        System.out.println(
                "ocorrera aproximadamente em "
                + Formatador.formatarMeses(
                        resultadoMeta.totalMeses)
                + ".");

        System.out.println();

        System.out.println(
                "A economia estimada em juros sera de "
                + Formatador.moeda(
                        economiaJuros)
                + ".");

        System.out.println();
        System.out.println("========================================");
    }

    public void exibirAmortizacaoUnica(
            Financiamento financiamento,
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comAmortizacao,
            double valorAmortizacao,
            int opcaoAmortizacao,
            String tipoFinanciamento) {

        double saldoAntes
                = financiamento.saldoDevedor;

        double saldoDepois
                = saldoAntes
                - valorAmortizacao;

        if (saldoDepois < 0) {
            saldoDepois = 0;
        }

        double economiaJuros
                = semAmortizacao.jurosTotais
                - comAmortizacao.jurosTotais;

        if (economiaJuros < 0) {
            economiaJuros = 0;
        }

        double economiaTotal
                = semAmortizacao.totalPago
                - comAmortizacao.totalPago;

        if (economiaTotal < 0) {
            economiaTotal = 0;
        }

        int mesesEconomizados
                = semAmortizacao.totalMeses
                - comAmortizacao.totalMeses;

        if (mesesEconomizados < 0) {
            mesesEconomizados = 0;
        }

        double percentualAntes
                = calcularPercentualQuitado(
                        financiamento.valorFinanciamento,
                        saldoAntes);

        double percentualDepois
                = calcularPercentualQuitado(
                        financiamento.valorFinanciamento,
                        saldoDepois);

        double reducaoParcela
                = semAmortizacao.parcelaInicial
                - comAmortizacao.parcelaInicial;

        if (reducaoParcela < 0) {
            reducaoParcela = 0;
        }

        double economiaPorReal
                = 0;

        if (valorAmortizacao > 0) {

            economiaPorReal
                    = economiaJuros
                    / valorAmortizacao;
        }

        double economiaPorMil
                = economiaPorReal
                * 1000;

        System.out.println();
        System.out.println("========================================");
        System.out.println("       RESULTADO DA AMORTIZACAO");
        System.out.println("========================================");

        System.out.println(
                "Tipo.....................: "
                + tipoFinanciamento);

        System.out.println(
                "Sistema..................: "
                + financiamento.sistemaAmortizacao);

        avisoSacre(
                financiamento.sistemaAmortizacao);

        System.out.println();

        System.out.println(
                "Valor financiado.........: "
                + Formatador.moeda(
                        financiamento.valorFinanciamento));

        System.out.println(
                "Saldo antes..............: "
                + Formatador.moeda(
                        saldoAntes));

        System.out.println(
                "Valor amortizado.........: "
                + Formatador.moeda(
                        valorAmortizacao));

        System.out.println(
                "Saldo depois.............: "
                + Formatador.moeda(
                        saldoDepois));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("QUITACAO DO FINANCIAMENTO");
        System.out.println("----------------------------------------");

        System.out.println(
                "Quitado antes............: "
                + String.format(
                        "%.2f%%",
                        percentualAntes));

        System.out.println(
                "Quitado depois...........: "
                + String.format(
                        "%.2f%%",
                        percentualDepois));

        System.out.println();

        if (saldoDepois == 0) {

            System.out.println(
                    "O financiamento foi totalmente quitado.");

        } else {

            System.out.println(
                    "Voce ja quitou aproximadamente "
                    + String.format(
                            "%.2f%%",
                            percentualDepois)
                    + " do financiamento.");
        }

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("JUROS");
        System.out.println("----------------------------------------");

        System.out.println(
                "Juros antes..............: "
                + Formatador.moeda(
                        semAmortizacao.jurosTotais));

        System.out.println(
                "Juros depois.............: "
                + Formatador.moeda(
                        comAmortizacao.jurosTotais));

        System.out.println(
                "Economia em juros........: "
                + Formatador.moeda(
                        economiaJuros));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("CUSTO TOTAL");
        System.out.println("----------------------------------------");

        System.out.println(
                "Total antes..............: "
                + Formatador.moeda(
                        semAmortizacao.totalPago));

        System.out.println(
                "Total depois.............: "
                + Formatador.moeda(
                        comAmortizacao.totalPago));

        System.out.println(
                "Reducao estimada.........: "
                + Formatador.moeda(
                        economiaTotal));

        System.out.println();

        if (opcaoAmortizacao == 1
                && saldoDepois > 0) {

            System.out.println("----------------------------------------");
            System.out.println("REDUCAO DA PARCELA");
            System.out.println("----------------------------------------");

            System.out.println(
                    "Parcela antes............: "
                    + Formatador.moeda(
                            semAmortizacao.parcelaInicial));

            System.out.println(
                    "Nova parcela.............: "
                    + Formatador.moeda(
                            comAmortizacao.parcelaInicial));

            System.out.println(
                    "Reducao aproximada.......: "
                    + Formatador.moeda(
                            reducaoParcela));

            System.out.println();
        }

        if (opcaoAmortizacao == 2
                || saldoDepois == 0) {

            System.out.println("----------------------------------------");
            System.out.println("REDUCAO DO PRAZO");
            System.out.println("----------------------------------------");

            System.out.println(
                    "Prazo antes..............: "
                    + semAmortizacao.totalMeses
                    + " meses");

            System.out.println(
                    "Prazo depois.............: "
                    + comAmortizacao.totalMeses
                    + " meses");

            System.out.println(
                    "Tempo economizado........: "
                    + mesesEconomizados
                    + " meses");

            System.out.println(
                    "Equivale a...............: "
                    + Formatador.formatarMeses(
                            mesesEconomizados));

            if (comAmortizacao.totalMeses > 0) {

                System.out.println(
                        "Quitacao estimada........: "
                        + Formatador.obterDataQuitacao(
                                comAmortizacao.totalMeses));
            }

            System.out.println();
        }

        System.out.println("----------------------------------------");
        System.out.println("IMPACTO DA AMORTIZACAO");
        System.out.println("----------------------------------------");

        System.out.println(
                "Economia por R$ 1........: "
                + Formatador.moeda(
                        economiaPorReal));

        System.out.println(
                "Economia por R$ 1.000....: "
                + Formatador.moeda(
                        economiaPorMil));

        System.out.println();

        System.out.println("========================================");
        System.out.println("CONCLUSAO");
        System.out.println("========================================");

        if (saldoDepois == 0) {

            System.out.println(
                    "Com a amortizacao de "
                    + Formatador.moeda(
                            valorAmortizacao)
                    + ",");

            System.out.println(
                    "o saldo devedor sera totalmente quitado.");

            System.out.println();

            System.out.println(
                    "A economia estimada em juros sera de "
                    + Formatador.moeda(
                            economiaJuros)
                    + ".");

        } else if (opcaoAmortizacao == 1) {

            System.out.println(
                    "Amortizando "
                    + Formatador.moeda(
                            valorAmortizacao)
                    + ",");

            System.out.println(
                    "sua parcela inicial pode cair de");

            System.out.println(
                    Formatador.moeda(
                            semAmortizacao.parcelaInicial)
                    + " para aproximadamente "
                    + Formatador.moeda(
                            comAmortizacao.parcelaInicial)
                    + ".");

            System.out.println();

            System.out.println(
                    "A economia estimada em juros sera de "
                    + Formatador.moeda(
                            economiaJuros)
                    + ".");

        } else {

            System.out.println(
                    "Amortizando "
                    + Formatador.moeda(
                            valorAmortizacao)
                    + ",");

            System.out.println(
                    "o prazo pode ser reduzido em aproximadamente");

            System.out.println(
                    Formatador.formatarMeses(
                            mesesEconomizados)
                    + ".");

            System.out.println();

            System.out.println(
                    "A economia estimada em juros sera de "
                    + Formatador.moeda(
                            economiaJuros)
                    + ".");
        }

        System.out.println();
        System.out.println("========================================");
    }

    public void exibirAmortizacaoMensal(
            Financiamento financiamento,
            ResultadoSimulacao semAmortizacao,
            ResultadoSimulacao comEstrategia,
            double amortizacaoInicial,
            double extraMensal,
            int mesesComExtra,
            boolean ateQuitar,
            String tipoFinanciamento) {

        double economiaJuros
                = semAmortizacao.jurosTotais
                - comEstrategia.jurosTotais;

        if (economiaJuros < 0) {
            economiaJuros = 0;
        }

        int mesesEconomizados
                = semAmortizacao.totalMeses
                - comEstrategia.totalMeses;

        if (mesesEconomizados < 0) {
            mesesEconomizados = 0;
        }

        double totalExtraProgramado;

        if (ateQuitar) {

            totalExtraProgramado
                    = extraMensal
                    * comEstrategia.totalMeses;

        } else {

            totalExtraProgramado
                    = extraMensal
                    * mesesComExtra;
        }

        double investimentoNaEstrategia
                = amortizacaoInicial
                + totalExtraProgramado;

        double economiaPorReal
                = 0;

        if (investimentoNaEstrategia > 0) {

            economiaPorReal
                    = economiaJuros
                    / investimentoNaEstrategia;
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("     AMORTIZACAO EXTRA MENSAL");
        System.out.println("========================================");

        System.out.println(
                "Tipo.....................: "
                + tipoFinanciamento);

        System.out.println(
                "Sistema..................: "
                + financiamento.sistemaAmortizacao);

        avisoSacre(
                financiamento.sistemaAmortizacao);

        System.out.println();

        System.out.println(
                "Saldo devedor atual.......: "
                + Formatador.moeda(
                        financiamento.saldoDevedor));

        if (amortizacaoInicial > 0) {

            System.out.println(
                    "Amortizacao inicial.......: "
                    + Formatador.moeda(
                            amortizacaoInicial));
        }

        System.out.println(
                "Extra mensal..............: "
                + Formatador.moeda(
                        extraMensal));

        if (ateQuitar) {

            System.out.println(
                    "Periodo da estrategia.....: "
                    + "ate a quitacao");

        } else {

            System.out.println(
                    "Periodo da estrategia.....: "
                    + mesesComExtra
                    + " meses");

            System.out.println(
                    "Equivale a................: "
                    + Formatador.formatarMeses(
                            mesesComExtra));
        }

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("PRAZO");
        System.out.println("----------------------------------------");

        System.out.println(
                "Prazo sem estrategia......: "
                + semAmortizacao.totalMeses
                + " meses");

        System.out.println(
                "Prazo com estrategia......: "
                + comEstrategia.totalMeses
                + " meses");

        System.out.println(
                "Tempo economizado.........: "
                + mesesEconomizados
                + " meses");

        System.out.println(
                "Equivale a................: "
                + Formatador.formatarMeses(
                        mesesEconomizados));

        System.out.println(
                "Quitacao estimada.........: "
                + Formatador.obterDataQuitacao(
                        comEstrategia.totalMeses));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("JUROS");
        System.out.println("----------------------------------------");

        System.out.println(
                "Juros sem estrategia......: "
                + Formatador.moeda(
                        semAmortizacao.jurosTotais));

        System.out.println(
                "Juros com estrategia......: "
                + Formatador.moeda(
                        comEstrategia.jurosTotais));

        System.out.println(
                "Economia estimada.........: "
                + Formatador.moeda(
                        economiaJuros));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("CUSTO TOTAL");
        System.out.println("----------------------------------------");

        System.out.println(
                "Total sem estrategia......: "
                + Formatador.moeda(
                        semAmortizacao.totalPago));

        System.out.println(
                "Total com estrategia......: "
                + Formatador.moeda(
                        comEstrategia.totalPago));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("IMPACTO");
        System.out.println("----------------------------------------");

        System.out.println(
                "Economia por R$ 1.........: "
                + Formatador.moeda(
                        economiaPorReal));

        System.out.println(
                "Economia por R$ 1.000.....: "
                + Formatador.moeda(
                        economiaPorReal * 1000));

        System.out.println();

        System.out.println("========================================");
        System.out.println("CONCLUSAO");
        System.out.println("========================================");

        if (amortizacaoInicial > 0) {

            System.out.println(
                    "Amortizando "
                    + Formatador.moeda(
                            amortizacaoInicial)
                    + " agora e mantendo");

            System.out.println(
                    Formatador.moeda(
                            extraMensal)
                    + " extras por mes,");
        } else {

            System.out.println(
                    "Mantendo uma amortizacao extra de");

            System.out.println(
                    Formatador.moeda(
                            extraMensal)
                    + " por mes,");
        }

        System.out.println();

        System.out.println(
                "voce quitara o financiamento em aproximadamente");

        System.out.println(
                Formatador.formatarMeses(
                        comEstrategia.totalMeses)
                + ".");

        System.out.println();

        System.out.println(
                "Isso representa uma reducao aproximada de");

        System.out.println(
                Formatador.formatarMeses(
                        mesesEconomizados)
                + " no prazo.");

        System.out.println();

        System.out.println(
                "A economia estimada em juros sera de "
                + Formatador.moeda(
                        economiaJuros)
                + ".");

        System.out.println();
        System.out.println("========================================");
    }

    public void exibirCustoEspera(
            Financiamento financiamento,
            ResultadoCustoEspera resultado,
            String tipoFinanciamento) {

        double custoMedioPorMes
                = 0;

        if (resultado.mesesEspera > 0) {

            custoMedioPorMes
                    = resultado.custoDaEspera
                    / resultado.mesesEspera;
        }

        System.out.println();
        System.out.println("========================================");
        System.out.println("     CUSTO DE ADIAR A AMORTIZACAO");
        System.out.println("========================================");

        System.out.println(
                "Tipo.....................: "
                + tipoFinanciamento);

        System.out.println(
                "Sistema..................: "
                + financiamento.sistemaAmortizacao);

        avisoSacre(
                financiamento.sistemaAmortizacao);

        System.out.println();

        System.out.println(
                "Saldo atual..............: "
                + Formatador.moeda(
                        resultado.saldoInicial));

        System.out.println(
                "Extra mensal planejado...: "
                + Formatador.moeda(
                        resultado.extraMensal));

        System.out.println(
                "Periodo de espera........: "
                + resultado.mesesEspera
                + " meses");

        System.out.println(
                "Equivale a...............: "
                + Formatador.formatarMeses(
                        resultado.mesesEspera));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("COMECANDO AGORA");
        System.out.println("----------------------------------------");

        System.out.println(
                "Quitacao em..............: "
                + resultado.prazoComecandoAgora
                + " meses");

        System.out.println(
                "Equivale a...............: "
                + Formatador.formatarMeses(
                        resultado.prazoComecandoAgora));

        System.out.println(
                "Data estimada............: "
                + Formatador.obterDataQuitacao(
                        resultado.prazoComecandoAgora));

        System.out.println(
                "Juros projetados.........: "
                + Formatador.moeda(
                        resultado.jurosComecandoAgora));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("ESPERANDO PARA COMECAR");
        System.out.println("----------------------------------------");

        System.out.println(
                "Tempo sem amortizacao....: "
                + resultado.mesesEspera
                + " meses");

        System.out.println(
                "Saldo apos a espera......: "
                + Formatador.moeda(
                        resultado.saldoDepoisEspera));

        System.out.println(
                "Juros pagos na espera....: "
                + Formatador.moeda(
                        resultado.jurosDuranteEspera));

        System.out.println(
                "Quitacao total em........: "
                + resultado.prazoComecandoDepois
                + " meses");

        System.out.println(
                "Equivale a...............: "
                + Formatador.formatarMeses(
                        resultado.prazoComecandoDepois));

        System.out.println(
                "Data estimada............: "
                + Formatador.obterDataQuitacao(
                        resultado.prazoComecandoDepois));

        System.out.println(
                "Juros projetados.........: "
                + Formatador.moeda(
                        resultado.jurosComecandoDepois));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("IMPACTO DA ESPERA");
        System.out.println("----------------------------------------");

        System.out.println(
                "Juros adicionais.........: "
                + Formatador.moeda(
                        resultado.custoDaEspera));

        System.out.println(
                "Tempo perdido............: "
                + resultado.mesesPerdidos
                + " meses");

        System.out.println(
                "Equivale a...............: "
                + Formatador.formatarMeses(
                        resultado.mesesPerdidos));

        System.out.println(
                "Custo medio por mes......: "
                + Formatador.moeda(
                        custoMedioPorMes));

        System.out.println();

        System.out.println("========================================");
        System.out.println("CONCLUSAO");
        System.out.println("========================================");

        System.out.println(
                "Se voce comecar a amortizar "
                + Formatador.moeda(
                        resultado.extraMensal)
                + " por mes agora,");

        System.out.println(
                "a quitacao ocorrera em aproximadamente "
                + Formatador.formatarMeses(
                        resultado.prazoComecandoAgora)
                + ".");

        System.out.println();

        System.out.println(
                "Se esperar "
                + Formatador.formatarMeses(
                        resultado.mesesEspera)
                + " para comecar,");

        System.out.println(
                "o custo adicional estimado sera de "
                + Formatador.moeda(
                        resultado.custoDaEspera)
                + " em juros.");

        if (resultado.mesesPerdidos > 0) {

            System.out.println();

            System.out.println(
                    "A quitacao tambem ocorrera aproximadamente");

            System.out.println(
                    Formatador.formatarMeses(
                            resultado.mesesPerdidos)
                    + " mais tarde.");
        }

        System.out.println();
        System.out.println("========================================");
    }

    private double calcularPercentualQuitado(
            double valorFinanciamento,
            double saldoDevedor) {

        if (valorFinanciamento <= 0) {

            return 0;
        }

        double percentual
                = ((valorFinanciamento - saldoDevedor)
                / valorFinanciamento)
                * 100;

        if (percentual < 0) {

            percentual = 0;
        }

        if (percentual > 100) {

            percentual = 100;
        }

        return percentual;
    }

    private void avisoSacre(
            String sistemaAmortizacao) {

        if (sistemaAmortizacao == null) {

            return;
        }

        if (sistemaAmortizacao
                .equalsIgnoreCase("SACRE")) {

            System.out.println();

            System.out.println(
                    "Observacao:");

            System.out.println(
                    "O calculo SACRE desta versao e uma estimativa.");

            System.out.println(
                    "O resultado real pode variar conforme indexadores,");

            System.out.println(
                    "recalculos e regras especificas do contrato bancario.");
        }
    }

    public void exibirAnaliseSistema(
            ResultadoAnaliseSistema resultado) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("       ANALISE DO SISTEMA");
        System.out.println("========================================");

        System.out.println();

        System.out.println(
                "Parcela informada.........: "
                + Formatador.moeda(
                        resultado.parcelaInformada));

        System.out.println();

        System.out.println(
                "PRICE estimada............: "
                + Formatador.moeda(
                        resultado.parcelaPriceEstimada));

        System.out.println(
                "Diferenca PRICE...........: "
                + Formatador.moeda(
                        resultado.diferencaPrice));

        System.out.println();

        System.out.println(
                "SAC estimada..............: "
                + Formatador.moeda(
                        resultado.parcelaSacEstimada));

        System.out.println(
                "Diferenca SAC.............: "
                + Formatador.moeda(
                        resultado.diferencaSac));

        System.out.println();

        System.out.println("----------------------------------------");
        System.out.println("RESULTADO");
        System.out.println("----------------------------------------");

        if (resultado.sistemaMaisProximo
                .equals("INDETERMINADO")) {

            System.out.println(
                    "Nao foi possivel apontar um sistema");

            System.out.println(
                    "mais proximo com os dados informados.");

        } else {

            System.out.println(
                    "Os dados apresentam maior proximidade");

            System.out.println(
                    "com o sistema "
                    + resultado.sistemaMaisProximo
                    + ".");
        }

        System.out.println();

        System.out.println("ATENCAO:");

        System.out.println(
                "Esta analise nao confirma o sistema");

        System.out.println(
                "utilizado no contrato.");

        System.out.println();

        System.out.println(
                "Seguros, tarifas, indexadores e outras");

        System.out.println(
                "condicoes podem alterar a parcela real.");

        System.out.println();

        System.out.println(
                "Para confirmacao, consulte o contrato");

        System.out.println(
                "ou a instituicao financeira.");

        System.out.println();

        System.out.println("========================================");
    }

}
