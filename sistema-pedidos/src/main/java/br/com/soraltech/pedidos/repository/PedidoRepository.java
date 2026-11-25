package br.com.soraltech.pedidos.repository;

import br.com.soraltech.pedidos.model.Pedido;

import java.util.ArrayList;
import java.util.List;

public class PedidoRepository {

    private PedidoRepository(){
    }

    private static final PedidoRepository INSTANCE = new PedidoRepository();

    public static PedidoRepository getInstance() {
        return INSTANCE;
    }

    private final List<Pedido> pedidos = new ArrayList<>();

    public void salvar(Pedido pedido) {
        pedidos.add(pedido);
    }

    public List<Pedido> listarTodos() {
        return List.copyOf(pedidos);
    }

}
