package br.com.soraltech.pedidos.strategy;

import java.math.BigDecimal;

public class SemDesconto implements DescontoStrategy{

    @Override
    public BigDecimal calcularDesconto(BigDecimal valor) {
        return BigDecimal.ZERO;
    }
}
