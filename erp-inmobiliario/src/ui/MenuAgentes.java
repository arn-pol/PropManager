package ui;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Agente;
import servicio.AgenteServicio;
import util.Entrada;

/**
 * Menú de consola para la gestión CRUD de agentes comerciales.
 */
public class MenuAgentes {

    private final AgenteServicio agenteServicio;

    /**
     * Crea el menú de agentes.
     *
     * @param agenteServicio servicio de agentes.
     */
    public MenuAgentes(AgenteServicio agenteServicio) {
        this.agenteServicio = agenteServicio;
    }

    /**
     * Muestra el menú de agentes y procesa las opciones del usuario.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE AGENTES =====");
            System.out.println("1. Crear agente");
            System.out.println("2. Listar agentes");
            System.out.println("3. Buscar agente por ID");
            System.out.println("4. Actualizar agente");
            System.out.println("5. Eliminar agente");
            System.out.println("0. Volver al menú principal");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 5);
            switch (opcion) {
                case 1:
                    crearAgente();
                    break;
                case 2:
                    listarAgentes();
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    actualizarAgente();
                    break;
                case 5:
                    eliminarAgente();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void crearAgente() {
        System.out.println("\n--- Alta de agente ---");
        String nombre = Entrada.leerTextoObligatorio("Nombre: ");
        String apellidos = Entrada.leerTextoObligatorio("Apellidos: ");
        String telefono = Entrada.leerTextoObligatorio("Teléfono: ");
        String email = Entrada.leerTextoObligatorio("Email: ");
        String codigoAgente = Entrada.leerTextoObligatorio("Código de agente (ej. AG-001): ");
        BigDecimal comision = Entrada.leerBigDecimal("Comisión (%): ");

        try {
            Agente creado = agenteServicio.crear(nombre, apellidos, telefono, email, codigoAgente, comision);
            System.out.println("Agente registrado correctamente:\n" + creado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al registrar el agente: " + e.getMessage());
        }
    }

    private void listarAgentes() {
        System.out.println("\n--- Listado de agentes ---");
        ArrayList<Agente> agentes = agenteServicio.listarTodos();
        if (agentes.isEmpty()) {
            System.out.println("No hay agentes registrados.");
            return;
        }
        for (Agente agente : agentes) {
            System.out.println(agente);
        }
    }

    private void buscarPorId() {
        int id = Entrada.leerEntero("ID del agente: ");
        Agente agente = agenteServicio.buscarPorId(id);
        if (agente == null) {
            System.out.println("No se encontró ningún agente con ID " + id + ".");
        } else {
            System.out.println(agente);
        }
    }

    private void actualizarAgente() {
        System.out.println("\n--- Actualizar agente ---");
        int id = Entrada.leerEntero("ID del agente a actualizar: ");
        Agente existente = agenteServicio.buscarPorId(id);
        if (existente == null) {
            System.out.println("No existe ningún agente con ID " + id + ".");
            return;
        }
        System.out.println("Datos actuales: " + existente);

        String nombre = Entrada.leerTextoObligatorio("Nuevo nombre: ");
        String apellidos = Entrada.leerTextoObligatorio("Nuevos apellidos: ");
        String telefono = Entrada.leerTextoObligatorio("Nuevo teléfono: ");
        String email = Entrada.leerTextoObligatorio("Nuevo email: ");
        String codigoAgente = Entrada.leerTextoObligatorio("Nuevo código de agente: ");
        BigDecimal comision = Entrada.leerBigDecimal("Nueva comisión (%): ");

        try {
            Agente actualizado = agenteServicio.actualizar(id, nombre, apellidos, telefono, email, codigoAgente, comision);
            System.out.println("Agente actualizado correctamente:\n" + actualizado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al actualizar el agente: " + e.getMessage());
        }
    }

    private void eliminarAgente() {
        int id = Entrada.leerEntero("ID del agente a eliminar: ");
        if (!Entrada.leerConfirmacion("¿Seguro que deseas eliminar el agente con ID " + id + "?")) {
            System.out.println("Operación cancelada.");
            return;
        }
        try {
            agenteServicio.eliminar(id);
            System.out.println("Agente eliminado correctamente.");
        } catch (DatoInvalidoException e) {
            System.out.println("Error al eliminar el agente: " + e.getMessage());
        }
    }
}
