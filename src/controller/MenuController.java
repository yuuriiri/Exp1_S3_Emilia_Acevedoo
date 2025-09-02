package controller;

import command.AgregarProductoCommand;
import command.EliminarProductoCommand;
import command.Invoker;
import java.util.List;
import java.util.Scanner;
import java.util.HashMap;
import model.Component;
import model.DescuentoDiezPorciento;
import model.DescuentoVeintePorciento;
import model.DiscountManager;
import model.Pedido;
import model.Producto;
import model.ProductoComponent;
import model.Usuario;
import view.VistaCarrito;
import view.VistaProductos;

/*
* Procesa la lógica de cada opción del menú
 */
public class MenuController {

    private final Scanner scanner = new Scanner(System.in);
    private final ProductoController productoController;
    private final Pedido pedido;
    private final Invoker invoker;
    private final VistaCarrito vistaCarrito;
    private final PedidoController pedidoController;

    // Gestión de usuarios
    private final HashMap<String, Usuario> usuarios;
    private Usuario usuarioLogueado;
    private static int contadorUsuarios = 1;

    public MenuController() {
        productoController = new ProductoController();
        pedido = new Pedido();
        pedidoController = new PedidoController(pedido);
        invoker = new Invoker();
        vistaCarrito = new VistaCarrito();
        usuarios = new HashMap<>();
        usuarioLogueado = null;
    }

    public void ejecutarOpcion(int opcionMenu) {
        List<Producto> lista = productoController.listarProductos();

        switch (opcionMenu) {
            case 1:
                // Mostrar productos
                System.out.println("\n-- PRODUCTOS DISPONIBLES --");
                VistaProductos.mostrarProductos(lista);
                break;

            case 2:
                if (usuarioLogueado == null) {
                    System.out.println("\nDebe iniciar sesión antes de comprar.");
                    break;
                }

                // Agregar producto al carrito
                System.out.println("\n-- AGREGAR PRODUCTOS AL CARRITO --");
                VistaProductos.mostrarProductos(lista);
                System.out.println("\nIngrese el ID del producto: ");
                int idProducto = scanner.nextInt();
                Producto producto = productoController.buscarProductoPorId(idProducto);

                if (producto != null) {
                    // Convertir Producto a ProductoComponent (Component)
                    ProductoComponent productoComponente = new ProductoComponent(producto.getPrecio(), producto.getNombreProducto());

                    AgregarProductoCommand cmd = new AgregarProductoCommand(pedido, productoComponente);
                    invoker.setCommand(cmd);
                    invoker.ejecutarCommand();
                } else {
                    System.out.println("\nProducto no encontrado.");
                }

                break;

            case 3:
                if (usuarioLogueado == null) {
                    System.out.println("\nDebe iniciar sesión antes de eliminar productos.");
                    break;
                }

                if (pedido.getProductos().isEmpty()) {
                    System.out.println("\nEl carrito esta vacio. No hay productos para eliminar.");
                    break;
                }

                // Mostrar carrito con indices
                System.out.println("\n-- ELIMINAR PRODUCTO DEL CARRITO --");
                for (int i = 0; i < pedido.getProductos().size(); i++) {
                    System.out.println((i + 1) + ". " + pedido.getProductos().get(i));
                }

                System.out.println("\nIngrese el numero del producto a eliminar: ");
                int indiceEliminar = scanner.nextInt() - 1;

                if (indiceEliminar >= 0 && indiceEliminar < pedido.getProductos().size()) {
                    Component productoAEliminar = pedido.getProductos().get(indiceEliminar);
                    EliminarProductoCommand eliminarCommand = new EliminarProductoCommand(pedidoController, productoAEliminar);
                    invoker.setCommand(eliminarCommand);
                    invoker.ejecutarCommand();
                } else {
                    System.out.println("\nProducto no encontrado en el carrito.");
                }

                break;

            case 4:
                if (usuarioLogueado == null) {
                    System.out.println("\nDebe iniciar sesion para aplicar descuentos.");
                    break;
                }

                // Mostrar carrito
                System.out.println("\n-- CARRO ACTUAL --");
                vistaCarrito.mostrarCarrito(pedido);

                // Pedir al usuario el índice del producto a aplicar descuento
                System.out.println("Ingrese el numero de producto al que desea aplicar descuento (1, 2, ...): ");
                int indiceProducto = scanner.nextInt() - 1;

                if (indiceProducto >= 0 && indiceProducto < pedido.getProductos().size()) {
                    Component productoSeleccionado = pedido.getProductos().get(indiceProducto);

                    // Aplicar descuento usando decorador
                    System.out.println("Seleccione tipo de descuento:");
                    System.out.println("1. 10% de descuento");
                    System.out.println("2. 20% de descuento");
                    int tipoDescuento = scanner.nextInt();

                    Component productoConDescuento = productoSeleccionado;

                    switch (tipoDescuento) {
                        case 1:
                            productoConDescuento = new DescuentoDiezPorciento(productoSeleccionado);
                            break;
                        case 2:
                            productoConDescuento = new DescuentoVeintePorciento(productoSeleccionado);
                            break;
                        default:
                            System.out.println("Opcion no valida. No se aplica descuento.");
                    }

                    // Reemplazar producto en el carrito
                    pedido.getProductos().set(indiceProducto, productoConDescuento);

                    // Usar DiscountManager (opcional, según flujo)
                    DiscountManager.getInstance().setComponent(productoConDescuento);
                    double precioFinal = DiscountManager.getInstance().aplicarDescuento();

                    System.out.println("\nDescuento aplicado. Precio final del producto: $" + precioFinal);
                } else {
                    System.out.println("Producto no encontrado en el carrito.");
                }
                break;

            case 5:
                if (usuarioLogueado == null) {
                    System.out.println("\nDebe iniciar sesion para ver el carrito.");
                    break;
                }
                // Mostrar carrito
                System.out.println("\n-- MOSTRAR CARRITO --");
                vistaCarrito.mostrarCarrito(pedido);
                break;

            case 6:
                // Registrar usuario
                System.out.println("\n-- REGISTRAR USUARIO --");
                System.out.print("Ingrese su nombre de usuario: ");
                String nombre = scanner.next();

                if (usuarios.containsKey(nombre)) {
                    System.out.println("\nEse usuario ya existe. Intente con otro nombre.");
                    break;
                }

                System.out.print("Ingrese contraseña: ");
                String contrasena = scanner.next();

                Usuario nuevoUsuario = new Usuario(contadorUsuarios++, nombre, contrasena);
                usuarios.put(nombre, nuevoUsuario);
                System.out.println("\nUsuario creado exitosamente.");
                break;

            case 7:
                // Iniciar sesión
                System.out.println("\n-- INICIAR SESION --");
                System.out.print("Ingrese nombre de usuario: ");
                String loginNombre = scanner.next();

                if (!usuarios.containsKey(loginNombre)) {
                    System.out.println("\nUsuario no encontrado. Registrese primero.");
                    break;
                }

                System.out.print("Ingrese contrasena: ");
                String loginPassword = scanner.next();

                Usuario usuario = usuarios.get(loginNombre);
                if (usuario.getContrasena().equals(loginPassword)) {
                    usuarioLogueado = usuario;
                    System.out.println("\nSesion iniciada correctamente. Bienvenido/a " + usuario.getNombre());
                } else {
                    System.out.println("\nContrasena incorrecta.");
                }
                break;

            case 0:
                // Salir
                System.out.println("\nSaliendo del sistema...");
                break;

            default:
                System.out.println("\nOpcion no valida. Intente de nuevo.");
        }
    }
}
