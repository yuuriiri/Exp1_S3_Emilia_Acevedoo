package command;

import model.Pedido;
import model.Component;
import model.DiscountManager;

public class AgregarProductoCommand implements Command {
    private Pedido pedido; 
    private Component producto; // cambiar de Producto a Component

    public AgregarProductoCommand(Pedido pedido, Component producto) {
        this.pedido = pedido;
        this.producto = producto;
    }
    
    @Override
    public void ejecutar() {
        // Aplicar descuento usando DiscountManager
        DiscountManager.getInstance().setComponent(producto);
        
        // Agregar al pedido
        pedido.agregarProducto(producto);
        
        System.out.println("Producto agregado al carrito con precio final: " + producto.getPrecioConDescuento());
    }
}
