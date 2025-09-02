package controller;

import java.util.ArrayList;
import java.util.List;
import model.Producto; 

/*
* Se encarga de manejar la lista de productos y responde peticiones
* del menu. 
*/

public class ProductoController {
    
    private final List<Producto> productos; 
    
    // Inicializa lista de productos 
    public ProductoController() {
        productos = new ArrayList<>();
        cargarProductos();
    }
    
    // Metodo para cargar productos
    private void cargarProductos() {
        productos.add(new Producto(1, "Polera basica", "Ropa Hombre", 9900));
        productos.add(new Producto(2, "Chaqueta de cuero", "Unisex", 39900));
        productos.add(new Producto(3, "Polera basica", "Ropa Mujer", 9900));
        productos.add(new Producto(4, "Jeans skinny", "Ropa Mujer", 19900));
        productos.add(new Producto(5, "Bufanda Lana", "Unisex", 10990));
        productos.add(new Producto(6, "Buzo", "Ropa Hombre", 12990));
        productos.add(new Producto(7, "Chaqueta Negra", "Unisex", 30990));
    }
    
    // Lista todos los productos
    public List<Producto> listarProductos() {
        return productos; 
    }
    
    // Busca un producto por su ID
    public Producto buscarProductoPorId(int id) {
        for (Producto p : productos) {
            if (p.getId() == id) {
                return p; 
            }
        }
        return null; 
    }
}
