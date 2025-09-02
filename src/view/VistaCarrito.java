package view;

import java.util.List;
import model.Component;
import model.Pedido;

public class VistaCarrito {

    public void mostrarCarrito(Pedido pedido) {
        List<Component> productos = pedido.getProductos();
        if (productos.isEmpty()) {
            System.out.println("El carrito está vacío.");
            return;
        }

        System.out.println("Carrito:");
        double total = 0;
        for (int i = 0; i < productos.size(); i++) {
            Component p = productos.get(i);
            System.out.println((i + 1) + ". " + p); 
            total += p.getPrecioConDescuento();
        }
        System.out.println("--------------");
        System.out.println("TOTAL: $" + total);
    }
}
