package excepciones;

/**
 * Excepción personalizada que representa un error de validación de datos
 * o el incumplimiento de una regla de negocio en PropManager.
 */
public class DatoInvalidoException extends Exception {

    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva excepción con el mensaje descriptivo indicado.
     *
     * @param mensaje descripción del error ocurrido.
     */
    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
