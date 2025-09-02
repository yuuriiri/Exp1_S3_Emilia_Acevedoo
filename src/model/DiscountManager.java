package model;

public class DiscountManager {

    private static DiscountManager instance;
    private Component component;

    private DiscountManager() {
    }

    public static DiscountManager getInstance() {
        if (instance == null) {
            instance = new DiscountManager();
        }
        return instance; 
    }
    
    public void setComponent(Component component) {
        this.component = component; 
    }
    
    public double aplicarDescuento() {
        if (component != null) {
            return component.getPrecioConDescuento();
        }
        return 0; 
    }
}
