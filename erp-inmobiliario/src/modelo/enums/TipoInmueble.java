package modelo.enums;

/**
 * Tipos de inmueble gestionados en PropManager.
 */
public enum TipoInmueble {
    PISO("Piso"),
    CASA("Casa"),
    LOCAL("Local"),
    TERRENO("Terreno"),
    GARAJE("Garaje");

    private final String descripcion;

    TipoInmueble(String descripcion) {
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
