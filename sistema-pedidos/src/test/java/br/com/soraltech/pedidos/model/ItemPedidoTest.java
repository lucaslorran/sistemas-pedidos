package br.com.soraltech.pedidos.model;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import static org.junit.jupiter.api.Assertions.assertThrows;

class ItemPedidoTest {

    @Test
    void deveCalcularSubtotalCorretamente() {

        Produto produto = new Produto(
                "Teclado",
                new BigDecimal("150.00")
        );

        ItemPedido item = new ItemPedido(produto, 3);

        BigDecimal subtotal = item.calcularSubtotal();

        assertEquals(
                new BigDecimal("450.00"),
                subtotal
        );
    }

    @Test
    void deveLancarExcecaoQuandoQuantidadeForZero() {

        Produto produto = new Produto(
                "Teclado",
                new BigDecimal("150.00")
        );

        assertThrows(
                IllegalArgumentException.class,
                () -> new ItemPedido(produto, 0)
        );
    }
}