package model;

public class DescuentoDiezPorciento extends Decorator {
    
    public DescuentoDiezPorciento(Component component) {
        super(component); 
    }
    
    @Override
    public double getPrecioConDescuento() {
        return super.getPrecioConDescuento() * 0.9; // 10% descuento 
    }
    
    @Override 
    public String toString() {
        return component.toString() + " (10% OFF)" + getPrecioConDescuento(); 
    }
}
