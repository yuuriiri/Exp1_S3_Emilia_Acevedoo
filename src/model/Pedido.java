package model;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private final List<Component> productos; 
    
    public Pedido() {
        productos = new ArrayList<>();
    }
    
    public void agregarProducto(Component producto) {
        productos.add(producto);
    }
    
    public void eliminarProducto(Component producto) {
        productos.remove(producto);
    }
    
    public List<Component> getProductos() {
        return productos; 
    }
    
    @Override
    public String toString() {
        if (productos.isEmpty()) {
            return "\nEl carrito esta vacio.";
        }
        StringBuilder sb = new StringBuilder("Carrito:\n");
        double total = 0; 
        for (Component p : productos) {
            sb.append(p).append("\n");
            total += p.getPrecioConDescuento();
        }
        sb.append("--------------\n");
        sb.append("TOTAL: $").append(total).append("\n");
        return sb.toString();
    }
}
