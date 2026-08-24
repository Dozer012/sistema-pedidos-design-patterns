package com.jose.pedidos.factory;

import com.jose.pedidos.strategy.FormaPagamento;
import com.jose.pedidos.strategy.PagamentoPix;

public class PixPagamentoFactory implements PagamentoFactory {

    @Override
    public FormaPagamento criarPagamento() {
        return new PagamentoPix();
    }
}
