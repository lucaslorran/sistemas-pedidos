
package br.com.soraltech.pedidos.strategy;

import java.math.BigDecimal;

public interface DescontoStrategy {

    BigDecimal calcularDesconto(BigDecimal valor);

}
