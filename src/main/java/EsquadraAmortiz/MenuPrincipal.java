/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EsquadraAmortiz;

/**
 *
 * @author marti
 */
import java.util.Scanner;
import java.util.InputMismatchException;

public class MenuPrincipal {

    private Scanner nc;
    private RelatorioConsole relatorioConsole;

    public MenuPrincipal() {

        nc
                = new Scanner(System.in);

        relatorioConsole
                = new RelatorioConsole();
    }

    public void iniciar() {

        try {

            System.out.println("========================================");
            System.out.println("       CONSULTOR DE AMORTIZACAO");
            System.out.println("     Simulador de Amortizacao V2.0");
            System.out.println("========================================");

            String tipoFinanciamento
                    = lerTipoFinanciamento();

            double valorFinanciamento
                    = lerValorFinanciamento();

            double saldoDevedor
                    = lerSaldoDevedor();

            double jurosFinanciamento
                    = lerJuros();

            int prazo
                    = lerPrazo();

            String sistemaAmortizacao
                    = lerSistemaAmortizacao();

            if (sistemaAmortizacao.equals("NAO_SEI")) {

                System.out.println();

                System.out.print(
                        "Valor atual da parcela (R$): ");

                double parcelaAtual
                        = nc.nextDouble();

                Financiamento financiamentoAnalise
                        = new Financiamento(
                                valorFinanciamento,
                                saldoDevedor,
                                jurosFinanciamento,
                                prazo,
                                "PRICE"
                        );

                AnalisadorSistemaAmortizacao analisador
                        = new AnalisadorSistemaAmortizacao();

                ResultadoAnaliseSistema resultadoAnalise
                        = analisador.analisar(
                                financiamentoAnalise,
                                parcelaAtual
                        );

                relatorioConsole.exibirAnaliseSistema(
                        resultadoAnalise
                );

                return;
            }

            Financiamento financiamentoOriginal
                    = new Financiamento(
                            valorFinanciamento,
                            saldoDevedor,
                            jurosFinanciamento,
                            prazo,
                            sistemaAmortizacao
                    );

            financiamentoOriginal.valorAmortizacao
                    = 0;

            ResultadoSimulacao semAmortizacao
                    = SimuladorAmortizacao.simularSemAmortizacao(
                            financiamentoOriginal
                    );

            exibirMenuPrincipal(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento
            );

        } catch (InputMismatchException erro) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("ENTRADA INVALIDA");
            System.out.println("========================================");

            System.out.println(
                    "Foi informado um valor em formato invalido.");

            System.out.println(
                    "Digite apenas numeros nos campos solicitados.");

        } catch (IllegalArgumentException erro) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("DADOS INVALIDOS");
            System.out.println("========================================");

            System.out.println(
                    erro.getMessage());

        } catch (IllegalStateException erro) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("SIMULACAO NAO CONCLUIDA");
            System.out.println("========================================");

            System.out.println(
                    erro.getMessage());

        } finally {

            nc.close();
        }
    }

    private String lerTipoFinanciamento() {

        System.out.println();

        System.out.println(
                "O que voce esta financiando?");

        System.out.println(
                "1 - Imovel");

        System.out.println(
                "2 - Veiculo");

        System.out.println(
                "3 - Maquina ou equipamento");

        System.out.println(
                "4 - Outro");

        System.out.print(
                "Opcao: ");

        int opcao
                = nc.nextInt();

        if (opcao == 1) {

            return "IMOVEL";
        }

        if (opcao == 2) {

            return "VEICULO";
        }

        if (opcao == 3) {

            return "MAQUINA OU EQUIPAMENTO";
        }

        if (opcao == 4) {

            return "OUTRO";
        }

        throw new IllegalArgumentException(
                "Opcao de financiamento invalida."
        );
    }

    private double lerValorFinanciamento() {

        System.out.println();

        System.out.print(
                "Valor do financiamento (R$): ");

        double valor
                = nc.nextDouble();

        if (!Double.isFinite(valor)
                || valor <= 0) {

            throw new IllegalArgumentException(
                    "Valor do financiamento invalido."
            );
        }

        return valor;
    }

    private double lerSaldoDevedor() {

        System.out.print(
                "Saldo devedor atual (R$): ");

        double saldo
                = nc.nextDouble();

        if (!Double.isFinite(saldo)
                || saldo <= 0) {

            throw new IllegalArgumentException(
                    "Saldo devedor invalido."
            );
        }

        return saldo;
    }

    private double lerJuros() {

        System.out.print(
                "Taxa de juros (% ao ano): ");

        double juros
                = nc.nextDouble();

        if (!Double.isFinite(juros)
                || juros < 0) {

            throw new IllegalArgumentException(
                    "Taxa de juros invalida."
            );
        }

        return juros;
    }

    private int lerPrazo() {

        System.out.print(
                "Prazo restante (meses): ");

        int prazo
                = nc.nextInt();

        if (prazo <= 0) {

            throw new IllegalArgumentException(
                    "O prazo deve ser maior que zero."
            );
        }

        return prazo;
    }

    private String lerSistemaAmortizacao() {

        System.out.println();

        System.out.println(
                "Sistema de amortizacao:");

        System.out.println(
                "1 - PRICE");

        System.out.println(
                "2 - SAC");

        System.out.println(
                "3 - SACRE");

        System.out.println(
                "4 - Nao sei");

        System.out.print(
                "Opcao: ");

        int opcao
                = nc.nextInt();

        if (opcao == 1) {

            return "PRICE";
        }

        if (opcao == 2) {

            return "SAC";
        }

        if (opcao == 3) {

            return "SACRE";
        }

        if (opcao == 4) {

            return "NAO_SEI";
        }

        throw new IllegalArgumentException(
                "Opcao de sistema invalida."
        );
    }

    private void exibirMenuPrincipal(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao,
            String tipoFinanciamento) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("O QUE VOCE DESEJA FAZER?");
        System.out.println("========================================");

        System.out.println(
                "1 - Simular uma estrategia de amortizacao");

        System.out.println(
                "2 - Descobrir quanto amortizar para quitar em X anos");

        System.out.println(
                "3 - Comparar cenarios de amortizacao mensal");

        System.out.println(
                "4 - Descobrir quanto custa adiar a amortizacao");

        System.out.print(
                "Opcao: ");

        int opcaoPrincipal
                = nc.nextInt();

        if (opcaoPrincipal == 1) {

            simularEstrategia(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento
            );

            return;
        }

        if (opcaoPrincipal == 2) {

            executarMetaQuitacao(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento
            );

            return;
        }

        if (opcaoPrincipal == 3) {

            executarComparadorCenarios(
                    financiamentoOriginal,
                    semAmortizacao
            );

            return;
        }

        if (opcaoPrincipal == 4) {

            executarCustoEspera(
                    financiamentoOriginal,
                    tipoFinanciamento
            );

            return;
        }

        throw new IllegalArgumentException(
                "Opcao principal invalida."
        );
    }

    private void executarMetaQuitacao(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao,
            String tipoFinanciamento) {

        System.out.println();

        System.out.print(
                "Em quantos anos deseja quitar? ");

        int anosDesejados
                = nc.nextInt();

        if (anosDesejados <= 0) {

            throw new IllegalArgumentException(
                    "A quantidade de anos deve ser maior que zero."
            );
        }

        int prazoDesejadoMeses
                = anosDesejados * 12;

        CalculadoraMetaQuitacao calculadoraMeta
                = new CalculadoraMetaQuitacao();

        boolean metaJaAtendida
                = calculadoraMeta.metaJaAtendida(
                        financiamentoOriginal,
                        prazoDesejadoMeses
                );

        if (metaJaAtendida) {

            System.out.println();
            System.out.println("========================================");
            System.out.println("           META DE QUITACAO");
            System.out.println("========================================");

            System.out.println(
                    "Seu financiamento ja termina dentro");

            System.out.println(
                    "da meta de "
                    + anosDesejados
                    + " ano(s).");

            System.out.println();

            System.out.println(
                    "Prazo atual..............: "
                    + semAmortizacao.totalMeses
                    + " meses");

            System.out.println(
                    "Equivale a...............: "
                    + Formatador.formatarMeses(
                            semAmortizacao.totalMeses));

            System.out.println(
                    "Extra mensal necessario..: "
                    + Formatador.moeda(0));

            System.out.println();
            System.out.println("========================================");

            return;
        }

        double extraMensalNecessario
                = calculadoraMeta.calcularExtraMensalNecessario(
                        financiamentoOriginal,
                        prazoDesejadoMeses
                );

        ResultadoSimulacao resultadoMeta
                = calculadoraMeta.simularMeta(
                        financiamentoOriginal,
                        prazoDesejadoMeses
                );

        relatorioConsole.exibirMetaQuitacao(
                financiamentoOriginal,
                semAmortizacao,
                resultadoMeta,
                extraMensalNecessario,
                prazoDesejadoMeses,
                tipoFinanciamento
        );
    }

    private void executarComparadorCenarios(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("     COMPARADOR DE CENARIOS");
        System.out.println("========================================");

        System.out.println();

        System.out.print(
                "Quanto voce consegue pagar alem da parcela por mes (R$): ");

        double valorMaximoMensal
                = nc.nextDouble();

        if (!Double.isFinite(valorMaximoMensal)
                || valorMaximoMensal <= 0) {

            throw new IllegalArgumentException(
                    "O valor mensal disponivel deve ser maior que zero."
            );
        }

        ComparadorCenariosAmortizacao comparador
                = new ComparadorCenariosAmortizacao();

        comparador.compararCenarios(
                financiamentoOriginal,
                semAmortizacao,
                valorMaximoMensal
        );
    }

    private void executarCustoEspera(
            Financiamento financiamentoOriginal,
            String tipoFinanciamento) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("     CUSTO DE ADIAR AMORTIZACAO");
        System.out.println("========================================");

        System.out.println();

        System.out.print(
                "Quanto pretende amortizar por mes (R$): ");

        double extraMensal
                = nc.nextDouble();

        if (!Double.isFinite(extraMensal)
                || extraMensal <= 0) {

            throw new IllegalArgumentException(
                    "O valor extra mensal deve ser maior que zero."
            );
        }

        System.out.print(
                "Quantos meses pretende esperar para comecar? ");

        int mesesEspera
                = nc.nextInt();

        if (mesesEspera <= 0) {

            throw new IllegalArgumentException(
                    "O periodo de espera deve ser maior que zero."
            );
        }

        CalculadoraCustoEspera calculadora
                = new CalculadoraCustoEspera();

        ResultadoCustoEspera resultado
                = calculadora.calcular(
                        financiamentoOriginal,
                        extraMensal,
                        mesesEspera
                );

        relatorioConsole.exibirCustoEspera(
                financiamentoOriginal,
                resultado,
                tipoFinanciamento
        );
    }

    private void simularEstrategia(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao,
            String tipoFinanciamento) {

        System.out.println();
        System.out.println("========================================");
        System.out.println("COMO VOCE DESEJA AMORTIZAR?");
        System.out.println("========================================");

        System.out.println(
                "1 - Amortizacao unica");

        System.out.println(
                "2 - Amortizacao mensal");

        System.out.println(
                "3 - Amortizacao unica + mensal");

        System.out.print(
                "Opcao: ");

        int tipoAmortizacao
                = nc.nextInt();

        if (tipoAmortizacao == 1) {

            simularAmortizacaoUnica(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento
            );

            return;
        }

        if (tipoAmortizacao == 2) {

            simularAmortizacaoMensal(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento,
                    false
            );

            return;
        }

        if (tipoAmortizacao == 3) {

            simularAmortizacaoMensal(
                    financiamentoOriginal,
                    semAmortizacao,
                    tipoFinanciamento,
                    true
            );

            return;
        }

        throw new IllegalArgumentException(
                "Opcao de estrategia invalida."
        );
    }

    private void simularAmortizacaoUnica(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao,
            String tipoFinanciamento) {

        System.out.println();

        System.out.print(
                "Valor para amortizar agora (R$): ");

        double valorAmortizacao
                = nc.nextDouble();

        if (!Double.isFinite(valorAmortizacao)
                || valorAmortizacao <= 0) {

            throw new IllegalArgumentException(
                    "O valor da amortizacao deve ser maior que zero."
            );
        }

        if (valorAmortizacao
                > financiamentoOriginal.saldoDevedor) {

            throw new IllegalArgumentException(
                    "A amortizacao nao pode ser maior que o saldo devedor."
            );
        }

        boolean quitacaoTotal
                = Math.abs(
                        valorAmortizacao
                        - financiamentoOriginal.saldoDevedor)
                < 0.000001;

        int opcaoAmortizacao
                = 2;

        if (!quitacaoTotal) {

            System.out.println();

            System.out.println(
                    "Como deseja usar a amortizacao?");

            System.out.println(
                    "1 - Reduzir o valor da parcela");

            System.out.println(
                    "2 - Reduzir o prazo do financiamento");

            System.out.print(
                    "Opcao: ");

            opcaoAmortizacao
                    = nc.nextInt();

            if (opcaoAmortizacao != 1
                    && opcaoAmortizacao != 2) {

                throw new IllegalArgumentException(
                        "Opcao de amortizacao invalida."
                );
            }
        }

        Financiamento financiamentoAmortizado
                = financiamentoOriginal.copiar();

        financiamentoAmortizado.valorAmortizacao
                = valorAmortizacao;

        ResultadoSimulacao comAmortizacao
                = SimuladorAmortizacao.simularAmortizacaoUnica(
                        financiamentoAmortizado,
                        opcaoAmortizacao
                );

        relatorioConsole.exibirAmortizacaoUnica(
                financiamentoOriginal,
                semAmortizacao,
                comAmortizacao,
                valorAmortizacao,
                opcaoAmortizacao,
                tipoFinanciamento
        );
    }

    private void simularAmortizacaoMensal(
            Financiamento financiamentoOriginal,
            ResultadoSimulacao semAmortizacao,
            String tipoFinanciamento,
            boolean possuiAmortizacaoInicial) {

        double amortizacaoInicial
                = 0;

        if (possuiAmortizacaoInicial) {

            System.out.println();

            System.out.print(
                    "Valor para amortizar agora (R$): ");

            amortizacaoInicial
                    = nc.nextDouble();

            if (!Double.isFinite(amortizacaoInicial)
                    || amortizacaoInicial <= 0) {

                throw new IllegalArgumentException(
                        "A amortizacao inicial deve ser maior que zero."
                );
            }

            if (amortizacaoInicial
                    >= financiamentoOriginal.saldoDevedor) {

                throw new IllegalArgumentException(
                        "Na estrategia unica + mensal, o valor inicial deve ser menor que o saldo devedor."
                );
            }
        }

        System.out.print(
                "Valor extra para amortizar por mes (R$): ");

        double extraMensal
                = nc.nextDouble();

        if (!Double.isFinite(extraMensal)
                || extraMensal <= 0) {

            throw new IllegalArgumentException(
                    "A amortizacao mensal deve ser maior que zero."
            );
        }

        System.out.println();

        System.out.println(
                "Por quanto tempo deseja fazer a amortizacao mensal?");

        System.out.println(
                "1 - Durante um periodo definido");

        System.out.println(
                "2 - Todos os meses ate quitar");

        System.out.print(
                "Opcao: ");

        int opcaoPeriodo
                = nc.nextInt();

        if (opcaoPeriodo != 1
                && opcaoPeriodo != 2) {

            throw new IllegalArgumentException(
                    "Opcao de periodo invalida."
            );
        }

        int mesesComExtra
                = 0;

        boolean ateQuitar
                = opcaoPeriodo == 2;

        if (!ateQuitar) {

            System.out.print(
                    "Durante quantos meses deseja amortizar? ");

            mesesComExtra
                    = nc.nextInt();

            if (mesesComExtra <= 0) {

                throw new IllegalArgumentException(
                        "A quantidade de meses deve ser maior que zero."
                );
            }
        }

        Financiamento financiamentoEstrategia
                = financiamentoOriginal.copiar();

        financiamentoEstrategia.valorAmortizacao
                = amortizacaoInicial;

        MotorAmortizacaoMensal motorMensal
                = new MotorAmortizacaoMensal();

        ResultadoSimulacao comEstrategia;

        if (ateQuitar) {

            comEstrategia
                    = motorMensal.simularAteQuitar(
                            financiamentoEstrategia,
                            extraMensal
                    );

        } else {

            comEstrategia
                    = motorMensal.simularDuranteMeses(
                            financiamentoEstrategia,
                            extraMensal,
                            mesesComExtra
                    );
        }

        relatorioConsole.exibirAmortizacaoMensal(
                financiamentoOriginal,
                semAmortizacao,
                comEstrategia,
                amortizacaoInicial,
                extraMensal,
                mesesComExtra,
                ateQuitar,
                tipoFinanciamento
        );
    }
}
