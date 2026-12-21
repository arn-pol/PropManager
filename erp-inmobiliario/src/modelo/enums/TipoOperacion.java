package modelo.enums;

/**
 * Tipos de operación inmobiliaria disponibles.
 */
public enum TipoOperacion {
    VENTA("Venta"),
    ALQUILER("Alquiler");

    private final String descripcion;

    TipoOperacion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return descripcion;
    }
}
