package br.com.soraltech.pedidos.strategy;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DescontoVIPTest {

    @Test
    void deveCalcularDescontoDeVintePorCento() {

        DescontoStrategy estrategia = new DescontoVIP();

        BigDecimal valor = new BigDecimal("1000.00");

        BigDecimal desconto = estrategia.calcularDesconto(valor);

        assertEquals(
                new BigDecimal("200.0000"),
                desconto
        );
    }
}