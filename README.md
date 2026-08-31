<div align="center">

# Esquadra Amortiz

### Quanto tempo e juros uma amortização pode economizar?

Simulador de financiamentos em **Java**, com estratégias de amortização,
comparação de cenários e planejamento de quitação pelo terminal.

**Java 17+ · Orientação a objetos · Interface de console · V2.0**

[Executar](#executar) · [Funcionalidades](#funcionalidades) · [Arquitetura](#arquitetura) · [Limitações](#limitações)

</div>

---

## O projeto

Um financiamento pode durar décadas. Este projeto transforma saldo devedor,
taxa de juros e prazo em simulações mensais para explorar o efeito de antecipar
pagamentos. Foi desenvolvido por **Guipson Martinho** para estudo, prática de
Java e portfólio de desenvolvimento de software.

O foco técnico está na separação entre entrada de dados, motores de cálculo,
comparação de resultados e apresentação no terminal. Não depende de banco de
dados, serviços externos ou bibliotecas de execução adicionais.

## Funcionalidades

| Pergunta | Recurso implementado |
| --- | --- |
| E se eu amortizar agora? | Amortização única, com opções de redução de parcela ou prazo. |
| E se eu pagar um extra mensal? | Aportes por um período definido ou até a quitação, inclusive combinados com aporte inicial. |
| Quanto preciso pagar para quitar em X anos? | Estimativa do aporte mensal por busca binária. |
| Qual cenário tem menor custo? | Comparação de cenários de amortização mensal. |
| Quanto custa começar depois? | Comparação do início imediato com o início adiado. |
| Qual sistema se aproxima do meu contrato? | Análise estimada a partir da parcela informada. |

O menu contempla imóveis, veículos, máquinas/equipamentos e outros bens.
Os motores implementam **PRICE**, **SAC** e uma **aproximação experimental de SACRE**.

## Executar

Requisito: **JDK 17 ou superior**, com `java` e `javac` disponíveis no terminal.
Execute os comandos na raiz deste repositório.

```sh
javac -encoding UTF-8 --release 17 -d target/classes src/main/java/EsquadraAmortiz/*.java
java -cp target/classes EsquadraAmortiz.SimuladorAmortizacao
```

No PowerShell, caso a expansão de `*.java` não funcione:

```powershell
javac -encoding UTF-8 --release 17 -d target/classes (Get-ChildItem src/main/java/EsquadraAmortiz/*.java).FullName
java -cp target/classes EsquadraAmortiz.SimuladorAmortizacao
```

Alternativa com Maven instalado:

```sh
mvn package
java -jar target/simulador-amortizacao-2.0.0.jar
```

No NetBeans, abra a pasta que contém `pom.xml` e execute a classe
`EsquadraAmortiz.SimuladorAmortizacao`.

**Entrada de valores:** não digite `R$` nem separadores de milhar. A leitura
de casas decimais segue a configuração regional da JVM; o exemplo usa inteiros
para funcionar independentemente dela.

## Experimente em um minuto

O arquivo [`examples/meta-quitacao.txt`](examples/meta-quitacao.txt) usa apenas
dados fictícios: imóvel de R$ 250.000, saldo de R$ 250.000, taxa anual de 12%,
360 meses restantes, sistema PRICE e meta de quitação em 10 anos.

No PowerShell, após compilar:

```powershell
Get-Content examples/meta-quitacao.txt | java -cp target/classes EsquadraAmortiz.SimuladorAmortizacao
```

No Linux/macOS:

```sh
java -cp target/classes EsquadraAmortiz.SimuladorAmortizacao < examples/meta-quitacao.txt
```

Veja a saída capturada em [`docs/exemplo-terminal.txt`](docs/exemplo-terminal.txt).

## Arquitetura

| Responsabilidade | Classes principais |
| --- | --- |
| Inicialização e interação | `SimuladorAmortizacao`, `MenuPrincipal` |
| Dados do financiamento e das parcelas | `Financiamento`, `Parcela`, `ResultadoSimulacao` |
| Cálculo e simulação mensal | `Calculadora`, `MotorSimulacao`, `MotorAmortizacaoMensal` |
| Metas, cenários e adiamento | `CalculadoraMetaQuitacao`, `ComparadorCenariosAmortizacao`, `CalculadoraCustoEspera` |
| Análise e comparação | `AnalisadorSistemaAmortizacao`, `ComparadorSimulacoes`, `ConsultorFinanceiro` |
| Apresentação | `RelatorioConsole`, `RelatorioFinanceiro`, `Formatador` |

```text
src/main/java/EsquadraAmortiz/  Código Java original
verification/                 Verificações executáveis sem bibliotecas externas
examples/                     Entrada fictícia reproduzível
docs/                         Saída de exemplo
.github/workflows/             Compilação e verificações no GitHub Actions
pom.xml                       Configuração Maven e JAR executável
```

## Verificar as simulações

Após compilar a aplicação:

```sh
javac -encoding UTF-8 --release 17 -d target/verification src/main/java/EsquadraAmortiz/*.java verification/VerificarSimulacoes.java
java -cp target/verification EsquadraAmortiz.VerificarSimulacoes
```

No PowerShell:

```powershell
javac -encoding UTF-8 --release 17 -d target/verification (Get-ChildItem src/main/java/EsquadraAmortiz/*.java).FullName (Resolve-Path verification/VerificarSimulacoes.java).Path
java -cp target/verification EsquadraAmortiz.VerificarSimulacoes
```

As verificações cobrem conservação do saldo, soma dos pagamentos, juros zero,
redução de prazo e juros com aportes extras nos três modelos, além da rejeição
de aporte mensal negativo. São verificações básicas, não uma auditoria completa
dos cálculos. O workflow executa esses mesmos comandos em cada push e pull request.
Elas são executadas separadamente de `mvn package`.

## Limitações

- Projeto educacional: as saídas são estimativas, não propostas bancárias nem orientação financeira personalizada.
- O código converte a taxa anual dividindo-a por 12; não faz conversão de taxa efetiva composta.
- SACRE é uma aproximação com recálculo periódico, não uma reprodução de todos os contratos.
- Não considera seguros, tarifas, tributos, indexadores ou demais condições contratuais.
- Os cálculos usam `double`; arredondamentos podem divergir de sistemas bancários.
- A identificação do sistema é estimada; uma parcela isolada não comprova o modelo contratado.
- A interface é de terminal, sem persistência ou interface gráfica.

## Próximas evoluções possíveis

- Ampliar a cobertura de testes de metas, adiamento e entradas extremas.
- Evoluir a representação monetária e as regras de arredondamento.
- Exportar relatórios em CSV e adicionar uma interface gráfica.

Esses itens são propostas de evolução, não recursos já implementados.

## Autor

**[Guipson Martinho · @el-Martinho](https://github.com/el-Martinho)**

Projeto desenvolvido para estudo, prática e portfólio, com auxílio de
Inteligência Artificial — ChatGPT, OpenAI.
