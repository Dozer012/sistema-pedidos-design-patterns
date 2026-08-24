package com.jose.pedidos.service;

import com.jose.pedidos.factory.PagamentoFactory;
import com.jose.pedidos.model.Pedido;
import com.jose.pedidos.strategy.FormaPagamento;

public class PedidoService {

    public void finalizarPedido(Pedido pedido, PagamentoFactory pagamentoFactory) {
        if (pedido == null) {
            throw new IllegalArgumentException("O pedido não pode ser nulo.");
        }
        if (pagamentoFactory == null) {
            throw new IllegalArgumentException("A fábrica de pagamento é obrigatória.");
        }

        System.out.printf("Finalizando pedido %d: %s%n",
                pedido.getId(), pedido.getDescricao());

        FormaPagamento formaPagamento = pagamentoFactory.criarPagamento();
        formaPagamento.pagar(pedido.getValor());

        System.out.println("Pedido finalizado com sucesso.");
    }
}
