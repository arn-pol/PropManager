package modelo;

import java.math.BigDecimal;

/**
 * Representa un agente comercial de la inmobiliaria.
 */
public class Agente extends Persona {

    private String codigoAgente;
    private BigDecimal comisionPorcentaje;

    /**
     * Crea un nuevo agente inmobiliario.
     *
     * @param id                 identificador único.
     * @param nombre             nombre del agente.
     * @param apellidos          apellidos del agente.
     * @param telefono           teléfono de contacto.
     * @param email              correo electrónico.
     * @param codigoAgente       código interno identificativo del agente.
     * @param comisionPorcentaje porcentaje de comisión sobre las operaciones.
     */
    public Agente(int id, String nombre, String apellidos, String telefono, String email,
                  String codigoAgente, BigDecimal comisionPorcentaje) {
        super(id, nombre, apellidos, telefono, email);
        this.codigoAgente = codigoAgente;
        this.comisionPorcentaje = comisionPorcentaje;
    }

    public String getCodigoAgente() {
        return codigoAgente;
    }

    public void setCodigoAgente(String codigoAgente) {
        this.codigoAgente = codigoAgente;
    }

    public BigDecimal getComisionPorcentaje() {
        return comisionPorcentaje;
    }

    public void setComisionPorcentaje(BigDecimal comisionPorcentaje) {
        this.comisionPorcentaje = comisionPorcentaje;
    }

    @Override
    public String toString() {
        return super.toString()
                + " | Código: " + codigoAgente
                + " | Comisión: " + comisionPorcentaje + " %";
    }
}
