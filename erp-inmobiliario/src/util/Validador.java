package util;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;

/**
 * Clase de utilidad con métodos estáticos para validar datos de entrada
 * y reglas básicas del dominio.
 */
public final class Validador {

    private Validador() {
    }

    /**
     * Comprueba que una cadena de texto no sea nula ni esté vacía.
     *
     * @param valor       texto a validar.
     * @param nombreCampo nombre del campo para el mensaje de error.
     * @throws DatoInvalidoException si el texto es nulo o está en blanco.
     */
    public static void validarTextoNoVacio(String valor, String nombreCampo) throws DatoInvalidoException {
        if (valor == null || valor.trim().isEmpty()) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' no puede estar vacío.");
        }
    }

    /**
     * Comprueba que un objeto no sea nulo.
     *
     * @param objeto      objeto a validar.
     * @param nombreCampo nombre del campo para el mensaje de error.
     * @throws DatoInvalidoException si el objeto es nulo.
     */
    public static void validarNoNulo(Object objeto, String nombreCampo) throws DatoInvalidoException {
        if (objeto == null) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' es obligatorio.");
        }
    }

    /**
     * Valida el formato básico de un correo electrónico.
     *
     * @param email dirección de correo a validar.
     * @throws DatoInvalidoException si el formato no es válido.
     */
    public static void validarEmail(String email) throws DatoInvalidoException {
        validarTextoNoVacio(email, "email");
        String limpio = email.trim();
        if (!limpio.matches("^[^\\s@]+@[^\\s@]+\\.[^\\s@]+$")) {
            throw new DatoInvalidoException("El correo electrónico no tiene un formato válido.");
        }
    }

    /**
     * Valida el formato básico de un teléfono (entre 9 y 15 dígitos, con prefijo '+' opcional).
     *
     * @param telefono número de teléfono a validar.
     * @throws DatoInvalidoException si el formato no es válido.
     */
    public static void validarTelefono(String telefono) throws DatoInvalidoException {
        validarTextoNoVacio(telefono, "teléfono");
        String limpio = telefono.trim().replace(" ", "").replace("-", "");
        if (!limpio.matches("^\\+?[0-9]{9,15}$")) {
            throw new DatoInvalidoException("El teléfono debe contener entre 9 y 15 dígitos.");
        }
    }

    /**
     * Comprueba que un número entero sea estrictamente mayor que cero.
     *
     * @param valor       valor entero a validar.
     * @param nombreCampo nombre del campo para el mensaje de error.
     * @throws DatoInvalidoException si el valor es menor o igual a cero.
     */
    public static void validarEnteroPositivo(int valor, String nombreCampo) throws DatoInvalidoException {
        if (valor <= 0) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' debe ser mayor que cero.");
        }
    }

    /**
     * Comprueba que un importe {@link BigDecimal} no sea nulo y sea mayor que cero.
     *
     * @param importe     cantidad monetaria a validar.
     * @param nombreCampo nombre del campo para el mensaje de error.
     * @throws DatoInvalidoException si el importe es nulo o menor o igual a cero.
     */
    public static void validarImportePositivo(BigDecimal importe, String nombreCampo) throws DatoInvalidoException {
        if (importe == null || importe.compareTo(BigDecimal.ZERO) <= 0) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' debe ser un importe mayor que cero.");
        }
    }

    /**
     * Comprueba que un rango de importes sea válido (ambos positivos y mínimo menor o igual que máximo).
     *
     * @param minimo importe mínimo.
     * @param maximo importe máximo.
     * @throws DatoInvalidoException si alguno no es positivo o el mínimo supera al máximo.
     */
    public static void validarRangoImportes(BigDecimal minimo, BigDecimal maximo) throws DatoInvalidoException {
        validarImportePositivo(minimo, "precio mínimo");
        validarImportePositivo(maximo, "precio máximo");
        if (minimo.compareTo(maximo) > 0) {
            throw new DatoInvalidoException("El precio mínimo no puede ser mayor que el precio máximo.");
        }
    }

    /**
     * Comprueba que un porcentaje esté comprendido entre 0 (exclusivo) y 100 (inclusivo).
     *
     * @param porcentaje  porcentaje a validar.
     * @param nombreCampo nombre del campo para el mensaje de error.
     * @throws DatoInvalidoException si el porcentaje está fuera del rango permitido.
     */
    public static void validarPorcentaje(BigDecimal porcentaje, String nombreCampo) throws DatoInvalidoException {
        if (porcentaje == null
                || porcentaje.compareTo(BigDecimal.ZERO) <= 0
                || porcentaje.compareTo(new BigDecimal("100")) > 0) {
            throw new DatoInvalidoException("El campo '" + nombreCampo + "' debe estar entre 0 y 100.");
        }
    }
}
