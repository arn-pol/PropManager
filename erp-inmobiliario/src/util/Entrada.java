package util;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.Scanner;

/**
 * Clase de utilidad para realizar lecturas seguras desde la consola
 * utilizando una única instancia de {@link Scanner}.
 */
public final class Entrada {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private Entrada() {
    }

    /**
     * Lee una línea de texto de la consola (puede estar vacía).
     *
     * @param mensaje texto mostrado al usuario.
     * @return cadena introducida sin espacios al inicio ni al final.
     */
    public static String leerTexto(String mensaje) {
        System.out.print(mensaje);
        return SCANNER.nextLine().trim();
    }

    /**
     * Lee una línea de texto obligatoria, repitiendo la petición si está vacía.
     *
     * @param mensaje texto mostrado al usuario.
     * @return cadena no vacía introducida por el usuario.
     */
    public static String leerTextoObligatorio(String mensaje) {
        while (true) {
            String texto = leerTexto(mensaje);
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("Error: este campo no puede estar vacío.");
        }
    }

    /**
     * Lee un número entero válido desde la consola.
     *
     * @param mensaje texto mostrado al usuario.
     * @return número entero introducido.
     */
    public static int leerEntero(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje);
            try {
                return Integer.parseInt(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número entero válido.");
            }
        }
    }

    /**
     * Lee una opción de menú comprendida dentro de un rango inclusivo.
     *
     * @param mensaje texto mostrado al usuario.
     * @param minimo  valor mínimo permitido.
     * @param maximo  valor máximo permitido.
     * @return opción entera válida dentro del rango.
     */
    public static int leerOpcionMenu(String mensaje, int minimo, int maximo) {
        while (true) {
            int valor = leerEntero(mensaje);
            if (valor >= minimo && valor <= maximo) {
                return valor;
            }
            System.out.println("Error: selecciona una opción entre " + minimo + " y " + maximo + ".");
        }
    }

    /**
     * Lee un importe decimal como {@link BigDecimal}, admitiendo coma o punto decimal.
     *
     * @param mensaje texto mostrado al usuario.
     * @return valor decimal introducido.
     */
    public static BigDecimal leerBigDecimal(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje).replace(",", ".");
            try {
                return new BigDecimal(entrada);
            } catch (NumberFormatException e) {
                System.out.println("Error: introduce un número decimal válido (ej. 150000 o 1250.50).");
            }
        }
    }

    /**
     * Lee una fecha con formato dd/MM/yyyy.
     *
     * @param mensaje texto mostrado al usuario.
     * @return fecha introducida.
     */
    public static LocalDate leerFecha(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje + " (dd/MM/yyyy): ");
            try {
                return LocalDate.parse(entrada, FORMATO_FECHA);
            } catch (DateTimeParseException e) {
                System.out.println("Error: formato de fecha inválido. Usa dd/MM/yyyy (ej. 25/05/2026).");
            }
        }
    }

    /**
     * Lee una fecha y hora con formato dd/MM/yyyy HH:mm.
     *
     * @param mensaje texto mostrado al usuario.
     * @return fecha y hora introducida.
     */
    public static LocalDateTime leerFechaHora(String mensaje) {
        while (true) {
            String entrada = leerTexto(mensaje + " (dd/MM/yyyy HH:mm): ");
            try {
                return LocalDateTime.parse(entrada, FORMATO_FECHA_HORA);
            } catch (DateTimeParseException e) {
                System.out.println("Error: formato inválido. Usa dd/MM/yyyy HH:mm (ej. 25/05/2026 11:30).");
            }
        }
    }

    /**
     * Solicita una confirmación sí/no al usuario.
     *
     * @param mensaje pregunta mostrada al usuario.
     * @return {@code true} si el usuario responde 's', {@code false} si responde 'n'.
     */
    public static boolean leerConfirmacion(String mensaje) {
        while (true) {
            String respuesta = leerTexto(mensaje + " (s/n): ").toLowerCase();
            if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                return true;
            }
            if (respuesta.equals("n") || respuesta.equals("no")) {
                return false;
            }
            System.out.println("Error: responde con 's' o 'n'.");
        }
    }
}
