package model;

public class DescuentoCategoria extends Decorator {
    private String categoria; 
    private String categoriaAplicable; 

    public DescuentoCategoria(String categoria, String categoriaAplicable, Component component) {
        super(component);
        this.categoria = categoria;
        this.categoriaAplicable = categoriaAplicable;
    }
    
    @Override 
    public double getPrecioConDescuento() {
        if(categoria.equalsIgnoreCase(categoriaAplicable)) {
            return super.getPrecioConDescuento() * 0.8; // 20% descuento
        }
        return super.getPrecioConDescuento(); 
    }
}
