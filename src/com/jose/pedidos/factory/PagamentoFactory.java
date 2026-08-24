package com.jose.pedidos.factory;

import com.jose.pedidos.strategy.FormaPagamento;

public interface PagamentoFactory {

    FormaPagamento criarPagamento();
}
