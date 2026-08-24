package com.jose.pedidos.factory;

import com.jose.pedidos.strategy.FormaPagamento;
import com.jose.pedidos.strategy.PagamentoBoleto;

public class BoletoPagamentoFactory implements PagamentoFactory {

    @Override
    public FormaPagamento criarPagamento() {
        return new PagamentoBoleto();
    }
}
