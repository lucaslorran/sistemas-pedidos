package br.com.soraltech.pedidos.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoTest {

    @Test
    void deveCalcularTotalSomandoTodosOsItens() {

        Produto teclado = new Produto(
                "Teclado",
                new BigDecimal("150.00")
        );

        Produto mouse = new Produto(
                "Mouse",
                new BigDecimal("80.00")
        );

        Pedido pedido = new Pedido();

        pedido.adicionarItem(new ItemPedido(teclado, 3));
        pedido.adicionarItem(new ItemPedido(mouse, 2));

        BigDecimal total = pedido.calcularTotal();

        assertEquals(
                new BigDecimal("610.00"),
                total
        );
    }
}