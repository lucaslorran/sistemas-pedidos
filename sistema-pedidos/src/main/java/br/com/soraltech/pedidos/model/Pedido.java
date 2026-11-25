package br.com.soraltech.pedidos.model;

import br.com.soraltech.pedidos.strategy.DescontoStrategy;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class Pedido {

    private List<ItemPedido> itens = new ArrayList<>();

    public void adicionarItem(ItemPedido item) {
        itens.add(item);
    }

    public List<ItemPedido> getItens() {
        return List.copyOf(itens);
    }

    public BigDecimal calcularTotal() {

        BigDecimal total = BigDecimal.ZERO;

        for (ItemPedido item : itens) {
            total = total.add(item.calcularSubtotal());
        }

        return total;
    }

    public BigDecimal calcularTotalComDesconto(DescontoStrategy estrategia) {

        BigDecimal total = calcularTotal();

        BigDecimal desconto = estrategia.calcularDesconto(total);

        return total.subtract(desconto);
    }
}
