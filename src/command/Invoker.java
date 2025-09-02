package command;

public class Invoker {
    private Command command; 
    
    public void setCommand(Command command) {
        this.command = command; 
    }
    
    public void ejecutarCommand() {
        if (command != null) {
            command.ejecutar(); 
        }
    }    
}
