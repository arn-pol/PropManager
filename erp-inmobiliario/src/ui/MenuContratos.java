package ui;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import modelo.Contrato;
import modelo.enums.TipoOperacion;
import servicio.ContratoServicio;
import util.Entrada;

/**
 * Menú de consola para la gestión de contratos de venta y alquiler.
 */
public class MenuContratos {

    private final ContratoServicio contratoServicio;

    /**
     * Crea el menú de contratos.
     *
     * @param contratoServicio servicio de contratos.
     */
    public MenuContratos(ContratoServicio contratoServicio) {
        this.contratoServicio = contratoServicio;
    }

    /**
     * Muestra el menú de contratos y procesa las opciones del usuario.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n===== GESTIÓN DE CONTRATOS =====");
            System.out.println("1. Crear contrato");
            System.out.println("2. Listar contratos");
            System.out.println("0. Volver al menú principal");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 2);
            switch (opcion) {
                case 1:
                    crearContrato();
                    break;
                case 2:
                    listarContratos();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }

    private void crearContrato() {
        System.out.println("\n--- Crear contrato ---");
        int idCliente = Entrada.leerEntero("ID del cliente: ");
        int idInmueble = Entrada.leerEntero("ID del inmueble: ");
        TipoOperacion tipoOperacion = seleccionarTipoOperacion();
        BigDecimal precioFinal = Entrada.leerBigDecimal("Precio final (€): ");
        LocalDate fecha = Entrada.leerFecha("Fecha del contrato");

        try {
            Contrato creado = contratoServicio.crear(idCliente, idInmueble, tipoOperacion, precioFinal, fecha);
            System.out.println("Contrato formalizado correctamente:\n" + creado);
        } catch (DatoInvalidoException e) {
            System.out.println("Error al crear el contrato: " + e.getMessage());
        }
    }

    private void listarContratos() {
        System.out.println("\n--- Listado de contratos ---");
        ArrayList<Contrato> contratos = contratoServicio.listarTodos();
        if (contratos.isEmpty()) {
            System.out.println("No hay contratos registrados.");
            return;
        }
        for (Contrato contrato : contratos) {
            System.out.println(contrato);
        }
    }

    private TipoOperacion seleccionarTipoOperacion() {
        TipoOperacion[] operaciones = TipoOperacion.values();
        System.out.println("Tipo de operación:");
        for (int i = 0; i < operaciones.length; i++) {
            System.out.println((i + 1) + ". " + operaciones[i].getDescripcion());
        }
        int indice = Entrada.leerOpcionMenu("Elige una opción: ", 1, operaciones.length);
        return operaciones[indice - 1];
    }
}
