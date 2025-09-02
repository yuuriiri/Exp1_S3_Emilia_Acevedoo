package model;

/*
* Solo guarda los datos de un producto 
*/

public class Producto {
    private int id; 
    private String nombreProducto;
    private String categoria;
    private double precio;

    // Constructor
    public Producto(int id, String nombreProducto, String categoria, double precio) {
        this.id = id;
        this.nombreProducto = nombreProducto;
        this.categoria = categoria;
        this.precio = precio;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNombreProducto() {
        return nombreProducto;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }
    
    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNombreProducto(String nombreProducto) {
        this.nombreProducto = nombreProducto;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }
    
    // Metodo toString para mostrar un producto de forma clara
    @Override
    public String toString() {
        return "ID: " + id + " | " + nombreProducto + " | " + categoria + " | $" + precio; 
    }
}
