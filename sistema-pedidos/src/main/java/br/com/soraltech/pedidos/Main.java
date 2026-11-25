
package br.com.soraltech.pedidos;

import br.com.soraltech.pedidos.facade.PedidoFacade;
import br.com.soraltech.pedidos.model.ItemPedido;
import br.com.soraltech.pedidos.model.Pedido;
import br.com.soraltech.pedidos.model.Produto;
import br.com.soraltech.pedidos.repository.PedidoRepository;
import br.com.soraltech.pedidos.strategy.DescontoNormal;

import java.math.BigDecimal;

public class Main {

    public static void main(String[] args) {

        Produto teclado = new Produto(
                "Teclado", new BigDecimal("150.00"));

        Produto mouse = new Produto(
                "Mouse", new BigDecimal("80.00"));

        Produto monitor = new Produto(
                "Monitor", new BigDecimal("899.90"));

        Pedido pedido = new Pedido();

        pedido.adicionarItem(new ItemPedido(teclado, 3));
        pedido.adicionarItem(new ItemPedido(mouse, 2));
        pedido.adicionarItem(new ItemPedido(monitor, 1));

        PedidoFacade facade = new PedidoFacade();

        BigDecimal totalNormal = facade.finalizarPedido(pedido, new DescontoNormal());

        System.out.println("=== PEDIDO FINALIZADO ===");
        System.out.println("Total original: R$ " + pedido.calcularTotal());
        System.out.println("Total com desconto normal: R$ " + totalNormal);

        System.out.println( "Pedidos salvos: " + PedidoRepository.getInstance().listarTodos().size()
        );
    }
}
