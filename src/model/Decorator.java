package model;

public abstract class Decorator implements Component {
    protected Component component; 
    
    public Decorator(Component component) {
        this.component = component; 
    }
    
    @Override 
    public double getPrecioConDescuento() {
        return component.getPrecioConDescuento();
    }   
}
