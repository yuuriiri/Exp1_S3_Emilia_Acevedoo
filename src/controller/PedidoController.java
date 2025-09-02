package controller;

import model.Pedido;
import model.Component;

public class PedidoController {
    
    private final Pedido pedido; 
    
    public PedidoController(Pedido pedido) {
        this.pedido = pedido; 
    }
    
    public void agregarProducto(Component producto) {
        pedido.agregarProducto(producto);
    }
    
    public boolean eliminarProducto(Component productoAEliminar) {
        if (pedido.getProductos().contains(productoAEliminar)) {
            pedido.eliminarProducto(productoAEliminar);
            return true; 
        }
        return false; 
    } 
    
    public Pedido getPedido() {
        return pedido; 
    }
}
