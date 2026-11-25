package br.com.soraltech.pedidos.strategy;

import java.math.BigDecimal;

public class DescontoNormal implements DescontoStrategy {

    @Override
    public BigDecimal calcularDesconto(BigDecimal valor) {
        return valor.multiply(new BigDecimal("0.10"));
    }
}
