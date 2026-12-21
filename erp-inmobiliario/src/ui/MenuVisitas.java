package ui;

import excepciones.DatoInvalidoException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import modelo.Visita;
import servicio.VisitaServicio;
import util.Entrada;

/**
 * Menú de consola para programar y consultar visitas a inmuebles.
 */
public class MenuVisitas {

    private final VisitaServicio visitaServicio;

    /**
     * Crea el menú de visitas.
     *
     * @param visitaServicio servicio de visitas.
     */
    public MenuVisitas(VisitaServicio visitaServicio) {
        this.visitaServicio = visitaServicio;
    }

    /**
     * Muestra el menú de visitas y procesa las opciones del usuario.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE VISITAS =====");
            System.out.println("1. Programar visita");
            System.out.println("2. Listar todas las visitas");
            System.out.println("3. Listar visitas por cliente");
            System.out.println("4. Listar visitas por inmueble");
            System.out.println("0. Volver al menú principal");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 4);
            switch (opcion) {
                case 1:
                    programarVisita();
                    break;
                case 2:
                    mostrarLista(visitaServicio.listarTodas(), "No hay visitas registradas.");
                    break;
                case 3:
                    listarPorCliente();
                    break;
                case 4:
                    listarPorInmueble();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void programarVisita() {
        System.out.println("\n--- Programar visita ---");
        int idCliente = Entrada.leerEntero("ID del cliente: ");
        int idInmueble = Entrada.leerEntero("ID del inmueble: ");
        int idAgente = Entrada.leerEntero("ID del agente: ");
        LocalDateTime fechaHora = Entrada.leerFechaHora("Fecha y hora de la visita");
        String observaciones = Entrada.leerTexto("Observaciones (opcional): ");

        try {
            Visita creada = visitaServicio.programar(idCliente, idInmueble, idAgente, fechaHora, observaciones);
            System.out.println("Visita programada correctamente:\n" + creada);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al programar la visita: " + e.getMessage());
        }
    }

    private void listarPorCliente() {
        int idCliente = Entrada.leerEntero("ID del cliente: ");
        mostrarLista(visitaServicio.listarPorCliente(idCliente),
                "No se encontraron visitas para el cliente con ID " + idCliente + ".");
    }

    private void listarPorInmueble() {
        int idInmueble = Entrada.leerEntero("ID del inmueble: ");
        mostrarLista(visitaServicio.listarPorInmueble(idInmueble),
                "No se encontraron visitas para el inmueble con ID " + idInmueble + ".");
    }

    private void mostrarLista(ArrayList<Visita> visitas, String mensajeVacio) {
        if (visitas.isEmpty()) {
            System.out.println(mensajeVacio);
            return;
        }
        for (Visita visita : visitas) {
            System.out.println(visita);
        }
    }
}
