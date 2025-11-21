package com.cafeteria.factory;

import com.cafeteria.model.Pedido;

import java.util.ArrayList;

public class PedidoConcretoFactory extends PedidoFactory {

    @Override
    public Pedido crearPedido() {
        Pedido pedido = new Pedido();
        pedido.setProductos(new ArrayList<>());
        pedido.setTotal(0.0);
        return pedido;
    }
}