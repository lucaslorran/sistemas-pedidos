package br.com.soraltech.pedidos.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoNormalTest {

    @Test
    void deveCalcularDescontoDeDezPorCento() {

        DescontoStrategy estrategia = new DescontoNormal();

        BigDecimal valor = new BigDecimal("1000.00");

        BigDecimal desconto = estrategia.calcularDesconto(valor);

        assertEquals(
                new BigDecimal("100.0000"),
                desconto
        );
    }
}