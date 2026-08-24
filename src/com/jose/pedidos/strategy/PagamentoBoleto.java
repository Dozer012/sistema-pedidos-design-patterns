package com.jose.pedidos.strategy;

public class PagamentoBoleto implements FormaPagamento {

    @Override
    public void pagar(double valor) {
        System.out.printf("Boleto de R$ %.2f gerado com sucesso.%n", valor);
    }
}
