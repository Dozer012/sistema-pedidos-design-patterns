package com.jose.pedidos.strategy;

public class PagamentoCartao implements FormaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.printf("Pagamento de R$ %.2f realizado com cartão.%n", valor);
    }
}
