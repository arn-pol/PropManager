package modelo;

import java.math.BigDecimal;

/**
 * Representa un cliente de la inmobiliaria interesado en comprar o alquilar inmuebles.
 */
public class Cliente extends Persona {

    private BigDecimal presupuestoMaximo;
    private String notas;

    /**
     * Crea un nuevo cliente.
     *
     * @param id                identificador único.
     * @param nombre            nombre del cliente.
     * @param apellidos         apellidos del cliente.
     * @param telefono          teléfono de contacto.
     * @param email             correo electrónico.
     * @param presupuestoMaximo presupuesto máximo disponible.
     * @param notas             notas o preferencias adicionales.
     */
    public Cliente(int id, String nombre, String apellidos, String telefono, String email,
                   BigDecimal presupuestoMaximo, String notas) {
        super(id, nombre, apellidos, telefono, email);
        this.presupuestoMaximo = presupuestoMaximo;
        this.notas = notas;
    }

    public BigDecimal getPresupuestoMaximo() {
        return presupuestoMaximo;
    }

    public void setPresupuestoMaximo(BigDecimal presupuestoMaximo) {
        this.presupuestoMaximo = presupuestoMaximo;
    }

    public String getNotas() {
        return notas;
    }

    public void setNotas(String notas) {
        this.notas = notas;
    }

    @Override
    public String toString() {
        String textoNotas = (notas == null || notas.isEmpty()) ? "Sin notas" : notas;
        return super.toString()
                + " | Presupuesto máx.: " + presupuestoMaximo + " €"
                + " | Notas: " + textoNotas;
    }
}
