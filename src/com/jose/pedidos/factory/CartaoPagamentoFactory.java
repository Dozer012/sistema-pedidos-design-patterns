package com.jose.pedidos.factory;

import com.jose.pedidos.strategy.FormaPagamento;
import com.jose.pedidos.strategy.PagamentoCartao;

public class CartaoPagamentoFactory implements PagamentoFactory {

    @Override
    public FormaPagamento criarPagamento() {
        return new PagamentoCartao();
    }
}
