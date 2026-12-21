package ui;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Inmueble;
import modelo.enums.EstadoInmueble;
import modelo.enums.TipoInmueble;
import servicio.InmuebleServicio;
import util.Entrada;

/**
 * Menú de consola para la gestión CRUD y búsquedas de inmuebles.
 */
public class MenuInmuebles {

    private final InmuebleServicio inmuebleServicio;

    /**
     * Crea el menú de inmuebles.
     *
     * @param inmuebleServicio servicio de inmuebles.
     */
    public MenuInmuebles(InmuebleServicio inmuebleServicio) {
        this.inmuebleServicio = inmuebleServicio;
    }

    /**
     * Muestra el menú de inmuebles y procesa las opciones del usuario.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE INMUEBLES =====");
            System.out.println("1. Crear inmueble");
            System.out.println("2. Listar todos los inmuebles");
            System.out.println("3. Buscar inmueble por ID");
            System.out.println("4. Actualizar inmueble");
            System.out.println("5. Eliminar inmueble");
            System.out.println("6. Filtrar por tipo de inmueble");
            System.out.println("7. Filtrar por rango de precio");
            System.out.println("8. Filtrar por estado");
            System.out.println("0. Volver al menú principal");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 8);
            switch (opcion) {
                case 1:
                    crearInmueble();
                    break;
                case 2:
                    mostrarLista(inmuebleServicio.listarTodos(), "No hay inmuebles registrados.");
                    break;
                case 3:
                    buscarPorId();
                    break;
                case 4:
                    actualizarInmueble();
                    break;
                case 5:
                    eliminarInmueble();
                    break;
                case 6:
                    filtrarPorTipo();
                    break;
                case 7:
                    filtrarPorRangoPrecio();
                    break;
                case 8:
                    filtrarPorEstado();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void crearInmueble() {
        System.out.println("\n--- Alta de inmueble ---");
        String direccion = Entrada.leerTextoObligatorio("Dirección: ");
        String ciudad = Entrada.leerTextoObligatorio("Ciudad: ");
        TipoInmueble tipo = seleccionarTipoInmueble();
        BigDecimal precio = Entrada.leerBigDecimal("Precio (€): ");
        int superficieM2 = Entrada.leerEntero("Superficie (m2): ");
        int idAgente = Entrada.leerEntero("ID del agente asignado: ");

        try {
            Inmueble creado = inmuebleServicio.crear(direccion, ciudad, tipo, precio, superficieM2, idAgente);
            System.out.println("Inmueble registrado correctamente:\n" + creado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al registrar el inmueble: " + e.getMessage());
        }
    }

    private void buscarPorId() {
        int id = Entrada.leerEntero("ID del inmueble: ");
        Inmueble inmueble = inmuebleServicio.buscarPorId(id);
        if (inmueble == null) {
            System.out.println("No se encontró ningún inmueble con ID " + id + ".");
        } else {
            System.out.println(inmueble);
        }
    }

    private void actualizarInmueble() {
        System.out.println("\n--- Actualizar inmueble ---");
        int id = Entrada.leerEntero("ID del inmueble a actualizar: ");
        Inmueble existente = inmuebleServicio.buscarPorId(id);
        if (existente == null) {
            System.out.println("No existe ningún inmueble con ID " + id + ".");
            return;
        }
        System.out.println("Datos actuales: " + existente);

        String direccion = Entrada.leerTextoObligatorio("Nueva dirección: ");
        String ciudad = Entrada.leerTextoObligatorio("Nueva ciudad: ");
        TipoInmueble tipo = seleccionarTipoInmueble();
        EstadoInmueble estado = seleccionarEstadoInmueble();
        BigDecimal precio = Entrada.leerBigDecimal("Nuevo precio (€): ");
        int superficieM2 = Entrada.leerEntero("Nueva superficie (m2): ");
        int idAgente = Entrada.leerEntero("Nuevo ID del agente asignado: ");

        try {
            Inmueble actualizado = inmuebleServicio.actualizar(
                    id, direccion, ciudad, tipo, estado, precio, superficieM2, idAgente
            );
            System.out.println("Inmueble actualizado correctamente:\n" + actualizado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al actualizar el inmueble: " + e.getMessage());
        }
    }

    private void eliminarInmueble() {
        int id = Entrada.leerEntero("ID del inmueble a eliminar: ");
        if (!Entrada.leerConfirmacion("¿Seguro que deseas eliminar el inmueble con ID " + id + "?")) {
            System.out.println("Operación cancelada.");
            return;
        }
        try {
            inmuebleServicio.eliminar(id);
            System.out.println("Inmueble eliminado correctamente.");
        } catch (DatoInvalidoException e) {
            System.out.println("Error al eliminar el inmueble: " + e.getMessage());
        }
    }

    private void filtrarPorTipo() {
        TipoInmueble tipo = seleccionarTipoInmueble();
        mostrarLista(inmuebleServicio.buscarPorTipo(tipo),
                "No se encontraron inmuebles de tipo " + tipo.getDescripcion() + ".");
    }

    private void filtrarPorRangoPrecio() {
        BigDecimal minimo = Entrada.leerBigDecimal("Precio mínimo (€): ");
        BigDecimal maximo = Entrada.leerBigDecimal("Precio máximo (€): ");
        try {
            ArrayList<Inmueble> resultado = inmuebleServicio.buscarPorRangoPrecio(minimo, maximo);
            mostrarLista(resultado, "No se encontraron inmuebles entre " + minimo + " € y " + maximo + " €.");
        } catch (DatoInvalidoException e) {
            System.out.println("Error en el filtro de precios: " + e.getMessage());
        }
    }

    private void filtrarPorEstado() {
        EstadoInmueble estado = seleccionarEstadoInmueble();
        mostrarLista(inmuebleServicio.buscarPorEstado(estado),
                "No se encontraron inmuebles en estado " + estado.getDescripcion() + ".");
    }

    private TipoInmueble seleccionarTipoInmueble() {
        TipoInmueble[] tipos = TipoInmueble.values();
        System.out.println("Tipo de inmueble:");
        for (int i = 0; i < tipos.length; i++) {
            System.out.println((i + 1) + ". " + tipos[i].getDescripcion());
        }
        int indice = Entrada.leerOpcionMenu("Elige una opción: ", 1, tipos.length);
        return tipos[indice - 1];
    }

    private EstadoInmueble seleccionarEstadoInmueble() {
        EstadoInmueble[] estados = EstadoInmueble.values();
        System.out.println("Estado del inmueble:");
        for (int i = 0; i < estados.length; i++) {
            System.out.println((i + 1) + ". " + estados[i].getDescripcion());
        }
        int indice = Entrada.leerOpcionMenu("Elige una opción: ", 1, estados.length);
        return estados[indice - 1];
    }

    private void mostrarLista(ArrayList<Inmueble> inmuebles, String mensajeVacio) {
        if (inmuebles.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }
        for (Inmueble inmueble : inmuebles) {
            System.out.println(inmueble);
        }
    }
}
