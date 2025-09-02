package view;

import java.util.List;
import model.Producto;

public class VistaProductos {
    
    public static void mostrarProductos(List<Producto> productos) {
        if (productos.isEmpty()) {
            System.out.println("\nNo hay productos disponibles.");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    } 
}
