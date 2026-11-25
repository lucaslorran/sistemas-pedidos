package br.com.soraltech.pedidos.facade;

import br.com.soraltech.pedidos.model.ItemPedido;
import br.com.soraltech.pedidos.model.Pedido;
import br.com.soraltech.pedidos.model.Produto;
import br.com.soraltech.pedidos.repository.PedidoRepository;
import br.com.soraltech.pedidos.strategy.DescontoNormal;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PedidoFacadeTest {

    @Test
    void deveFinalizarPedidoAplicandoDescontoESalvando() {

        Produto produto = new Produto(
                "Teclado",
                new BigDecimal("100.00")
        );

        Pedido pedido = new Pedido();
        pedido.adicionarItem(new ItemPedido(produto, 2));

        PedidoFacade facade = new PedidoFacade();

        int quantidadeAntes = PedidoRepository.getInstance().listarTodos().size();

        BigDecimal totalFinal =
                facade.finalizarPedido(
                        pedido,
                        new DescontoNormal()
                );

        assertEquals(
                new BigDecimal("180.0000"),
                totalFinal
        );

        assertEquals(
                quantidadeAntes + 1,
                PedidoRepository.getInstance().listarTodos().size()
        );


    }
}