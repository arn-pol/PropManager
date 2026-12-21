package modelo.enums;

/**
 * Estados posibles de un inmueble en la cartera inmobiliaria.
 */
public enum EstadoInmueble {
    DISPONIBLE("Disponible"),
    RESERVADO("Reservado"),
    VENDIDO("Vendido"),
    ALQUILADO("Alquilado");

    private final String descripcion;

    EstadoInmueble(String descripcion) {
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
