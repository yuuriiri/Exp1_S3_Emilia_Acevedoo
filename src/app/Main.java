package app;

import java.util.Scanner;
import view.MenuPrincipal;
import controller.MenuController;

/*
* Arranca el programa y gestiona el ciclo
*/
public class Main {

    public static void main(String[] args) {
        final Scanner scanner = new Scanner(System.in);
        MenuController menuController = new MenuController();

        int opcionMenu;
        do {
            MenuPrincipal.mostrarMenu();
            System.out.println("> Seleccione una opcion: ");
            
            // Valida entrada numeria
            while (!scanner.hasNextInt()) {
                System.out.println("\nOpcion invalida. Ingrese un numero.");
            }
            opcionMenu = scanner.nextInt();
            
            //La acción pasa el controlador
            menuController.ejecutarOpcion(opcionMenu);

        } while (opcionMenu != 0);
        
        System.out.println("\nGracias por usar nuestra app!!");
        scanner.close();
    }

}
