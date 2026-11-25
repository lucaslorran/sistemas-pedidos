package br.com.soraltech.pedidos.facade;

import br.com.soraltech.pedidos.model.Pedido;
import br.com.soraltech.pedidos.repository.PedidoRepository;
import br.com.soraltech.pedidos.strategy.DescontoStrategy;

import java.math.BigDecimal;

public class PedidoFacade {

    private final PedidoRepository repositorio;

    public PedidoFacade(){
        this.repositorio = PedidoRepository.getInstance();
    }

    public BigDecimal finalizarPedido(Pedido pedido, DescontoStrategy estrategia) {

        BigDecimal totalFinal = pedido.calcularTotalComDesconto(estrategia);

        repositorio.salvar(pedido);

        return totalFinal;
    }

}
