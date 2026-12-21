package ui;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Cliente;
import servicio.ClienteServicio;
import util.Entrada;

/**
 * Menú de consola para la gestión CRUD de clientes.
 */
public class MenuClientes {

    private final ClienteServicio clienteServicio;

    /**
     * Crea el menú de clientes.
     *
     * @param clienteServicio servicio de clientes.
     */
    public MenuClientes(ClienteServicio clienteServicio) {
        this.clienteServicio = clienteServicio;
    }

    /**
     * Muestra el menú de clientes y procesa las opciones del usuario.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE CLIENTES =====");
            System.out.println("1. Crear cliente");
            System.out.println("2. Listar clientes");
            System.out.println("3. Buscar cliente por ID");
            System.out.println("4. Actualizar cliente");
            System.out.println("5. Eliminar cliente");
            System.out.println("0. Volver al menú principal");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 5);
            switch (opcion) {
                case 1:
                    crearCliente();
                    break;
                case 2:
                    listarClientes();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    actualizarCliente();
                    break;
                case 5:
                    eliminarCliente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void crearCliente() {
        System.out.println("\n--- Alta de cliente ---");
        String nombre = Entrada.leerTextoObligatorio("Nombre: ");
        String apellidos = Entrada.leerTextoObligatorio("Apellidos: ");
        String telefono = Entrada.leerTextoObligatorio("Teléfono: ");
        String email = Entrada.leerTextoObligatorio("Email: ");
        BigDecimal presupuesto = Entrada.leerBigDecimal("Presupuesto máximo (€): ");
        String notas = Entrada.leerTexto("Notas (opcional): ");

        try {
            Cliente creado = clienteServicio.crear(nombre, apellidos, telefono, email, presupuesto, notas);
            System.out.println("Cliente registrado correctamente:\n" + creado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al registrar el cliente: " + e.getMessage());
        }
    }

    private void listarClientes() {
        System.out.println("\n--- Listado de clientes ---");
        ArrayList<Cliente> clientes = clienteServicio.listarTodos();
        if (clientes.isEmpty()) {
            System.out.println("No hay clientes registrados.");
            return;
        }
        for (Cliente cliente : clientes) {
            System.out.println(cliente);
        }
    }

    private void buscarPorId() {
        int id = Entrada.leerEntero("ID del cliente: ");
        Cliente cliente = clienteServicio.buscarPorId(id);
        if (cliente == null) {
            System.out.println("No se encontró ningún cliente con ID " + id + ".");
        } else {
            System.out.println(cliente);
        }
    }

    private void actualizarCliente() {
        System.out.println("\n--- Actualizar cliente ---");
        int id = Entrada.leerEntero("ID del cliente a actualizar: ");
        Cliente existente = clienteServicio.buscarPorId(id);
        if (existente == null) {
            System.out.println("No existe ningún cliente con ID " + id + ".");
            return;
        }
        System.out.println("Datos actuales: " + existente);

        String nombre = Entrada.leerTextoObligatorio("Nuevo nombre: ");
        String apellidos = Entrada.leerTextoObligatorio("Nuevos apellidos: ");
        String telefono = Entrada.leerTextoObligatorio("Nuevo teléfono: ");
        String email = Entrada.leerTextoObligatorio("Nuevo email: ");
        BigDecimal presupuesto = Entrada.leerBigDecimal("Nuevo presupuesto máximo (€): ");
        String notas = Entrada.leerTexto("Nuevas notas (opcional): ");

        try {
            Cliente actualizado = clienteServicio.actualizar(id, nombre, apellidos, telefono, email, presupuesto, notas);
            System.out.println("Cliente actualizado correctamente:\n" + actualizado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al actualizar el cliente: " + e.getMessage());
        }
    }

    private void eliminarCliente() {
        int id = Entrada.leerEntero("ID del cliente a eliminar: ");
        if (!Entrada.leerConfirmacion("¿Seguro que deseas eliminar el cliente con ID " + id + "?")) {
            System.out.println("Operación cancelada.");
            return;
        }
        try {
            clienteServicio.eliminar(id);
            System.out.println("Cliente eliminado correctamente.");
        } catch (DatoInvalidoException e) {
            System.out.println("Error al eliminar el cliente: " + e.getMessage());
        }
    }
}
