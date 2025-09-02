package model;

public class DescuentoVeintePorciento extends Decorator {
    
    public DescuentoVeintePorciento(Component component) {
        super(component); 
    }
    
    @Override
    public double getPrecioConDescuento() {
        return super.getPrecioConDescuento() * 0.8; // 10% descuento 
    }
    
    @Override 
    public String toString() {
        return component.toString() + " (20% OFF) - $" + getPrecioConDescuento(); 
    }
}

