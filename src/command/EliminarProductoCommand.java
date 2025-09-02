package command;

import controller.PedidoController;
import model.Component;

public class EliminarProductoCommand implements Command {
    
    private PedidoController pedidoController; 
    private Component producto; // Cambiar de idProducto a Component

    public EliminarProductoCommand(PedidoController pedidoController, Component producto) {
        this.pedidoController = pedidoController;
        this.producto = producto;
    }
    
    @Override 
    public void ejecutar() {
        boolean eliminado = pedidoController.eliminarProducto(producto);
        if (eliminado) {
            System.out.println("\nProducto eliminado del carrito: " + producto);
        } else {
            System.out.println("\nEl producto no fue encontrado en su carrito: " + producto);
        }
    }
    
}
