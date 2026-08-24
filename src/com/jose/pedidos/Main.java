package com.jose.pedidos;

import com.jose.pedidos.factory.BoletoPagamentoFactory;
import com.jose.pedidos.factory.CartaoPagamentoFactory;
import com.jose.pedidos.factory.PagamentoFactory;
import com.jose.pedidos.factory.PixPagamentoFactory;
import com.jose.pedidos.model.Pedido;
import com.jose.pedidos.service.PedidoService;

public class Main {

    public static void main(String[] args) {
        PedidoService pedidoService = new PedidoService();

        processarPedido(pedidoService,
                new Pedido(1, "Teclado mecânico", 250.00),
                new PixPagamentoFactory());

        processarPedido(pedidoService,
                new Pedido(2, "Monitor", 1_200.00),
                new CartaoPagamentoFactory());

        processarPedido(pedidoService,
                new Pedido(3, "Mouse", 150.00),
                new BoletoPagamentoFactory());
    }

    private static void processarPedido(
            PedidoService pedidoService,
            Pedido pedido,
            PagamentoFactory pagamentoFactory) {

        pedidoService.finalizarPedido(pedido, pagamentoFactory);
        System.out.println("----------------------------------------");
    }
}
