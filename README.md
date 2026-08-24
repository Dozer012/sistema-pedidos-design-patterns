# Sistema de Pedidos com Design Patterns

Projeto desenvolvido em Java puro para demonstrar, de forma prática, os padrões de projeto **Strategy** e **Factory Method**.

## Objetivo

O sistema finaliza pedidos utilizando diferentes formas de pagamento: Pix, cartão ou boleto. A regra de cada pagamento fica isolada em sua própria classe e o sistema pode receber novas formas de pagamento sem alterar as classes existentes.

## Padrões utilizados

### Strategy

A interface `FormaPagamento` define a operação `pagar()`. As classes `PagamentoPix`, `PagamentoCartao` e `PagamentoBoleto` oferecem implementações diferentes dessa operação.

Esse padrão evita grandes estruturas de `if` ou `switch` dentro do serviço e permite trocar o comportamento de pagamento durante a execução.

### Factory Method

A interface `PagamentoFactory` declara o método `criarPagamento()`. Cada fábrica concreta decide qual estratégia será criada:

- `PixPagamentoFactory` cria `PagamentoPix`;
- `CartaoPagamentoFactory` cria `PagamentoCartao`;
- `BoletoPagamentoFactory` cria `PagamentoBoleto`.

Assim, o `PedidoService` não precisa utilizar `new` para conhecer as classes concretas de pagamento.

## Estrutura

```text
src/com/jose/pedidos/
├── Main.java
├── factory/
│   ├── PagamentoFactory.java
│   ├── PixPagamentoFactory.java
│   ├── CartaoPagamentoFactory.java
│   └── BoletoPagamentoFactory.java
├── model/
│   └── Pedido.java
├── service/
│   └── PedidoService.java
└── strategy/
    ├── FormaPagamento.java
    ├── PagamentoPix.java
    ├── PagamentoCartao.java
    └── PagamentoBoleto.java
```

## Como executar no Eclipse

1. Crie ou importe um projeto Java.
2. Copie a pasta `src` para o projeto.
3. Abra `Main.java`.
4. Clique com o botão direito e selecione **Run As > Java Application**.

## Como executar pelo terminal

É necessário ter o JDK 17 ou superior instalado.

No Windows PowerShell, dentro da pasta do projeto:

```powershell
New-Item -ItemType Directory -Force out
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse src -Filter *.java).FullName
java -cp out com.jose.pedidos.Main
```

No Linux ou WSL:

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src -name "*.java")
java -cp out com.jose.pedidos.Main
```

## Exemplo de saída

```text
Finalizando pedido 1: Teclado mecânico
Pagamento de R$ 250,00 realizado via Pix.
Pedido finalizado com sucesso.
----------------------------------------
```

## Como adicionar outra forma de pagamento

Para adicionar uma carteira digital, por exemplo:

1. Crie `PagamentoCarteiraDigital` implementando `FormaPagamento`.
2. Crie `CarteiraDigitalPagamentoFactory` implementando `PagamentoFactory`.
3. Use a nova fábrica ao finalizar um pedido.

Isso demonstra o princípio **aberto/fechado (Open/Closed Principle)**: o sistema pode ser ampliado sem modificar as implementações existentes.

## Autor

José Inacio Gaio dos Santos — Engenharia de Software, UNIGUAÇU.
