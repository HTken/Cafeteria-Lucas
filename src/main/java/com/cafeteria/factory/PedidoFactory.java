package com.cafeteria.factory;

import com.cafeteria.model.Pedido;

public abstract class PedidoFactory {
    public abstract Pedido crearPedido();
}