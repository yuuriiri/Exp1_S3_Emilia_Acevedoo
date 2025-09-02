package controller;

import java.util.Map;
import model.Usuario;

public class UsuarioController {
    private Map<String, Usuario> usuarios; //clave: nombre
    private int contadorId; 

    public UsuarioController(Map<String, Usuario> usuarios, int contadorId) {
        this.usuarios = usuarios;
        this.contadorId = contadorId;
    }
    
    public Usuario registrarUsuario(String nombre, String contrasena) {
        if (usuarios.containsKey(nombre)) {
            System.out.println("\nEl nombre de usuario ya existe.");
            return null; 
        }
        
        Usuario usuario = new Usuario(contadorId++, nombre, contrasena);
        usuarios.put(nombre, usuario);
        System.out.println("\nUsuario registrado correctamente: " + usuario);
        return usuario;
    }
    
    public Usuario login(String nombre, String contrasena) {
        Usuario usuario = usuarios.get(nombre);
        if (usuarios != null && usuario.getContrasena().equals(contrasena)) {
            System.out.println("\nInicio de sesion exitoso!");
            System.out.println("Bienvenido/a " + usuario.getNombre());
            return usuario;
        }
        System.out.println("\nUsuario o contrasena incorrectos.");
        return null; 
    }
    
    public void listarUsuarios() {
        if (usuarios.isEmpty()) {
            System.out.println("\nNo hay usuarios registrados.");
            return; 
        }
        System.out.println("\nLISTA DE USUARIOS:");
        for (Usuario u : usuarios.values()) {
            System.out.println(u);
        }
    }

   
    
    
    
    
}
