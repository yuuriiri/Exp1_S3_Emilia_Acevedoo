package model;

public class ProductoComponent implements Component {
    private double precio; 
    private String nombre;

    public ProductoComponent(double precio, String nombre) {
        this.precio = precio; 
        this.nombre = nombre;
    }
    
    @Override 
    public double getPrecioConDescuento() {
        return precio; 
    } 

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre + " - $" + precio;
    }
}
