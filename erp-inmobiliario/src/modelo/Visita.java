package modelo;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Representa una visita programada de un cliente a un inmueble junto a un agente.
 */
public class Visita {

    private static final DateTimeFormatter FORMATO_FECHA_HORA = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    private int id;
    private Cliente cliente;
    private Inmueble inmueble;
    private Agente agente;
    private LocalDateTime fechaHora;
    private String observaciones;

    /**
     * Crea una nueva visita.
     *
     * @param id            identificador único.
     * @param cliente       cliente visitante.
     * @param inmueble      inmueble a visitar.
     * @param agente        agente encargado de la visita.
     * @param fechaHora     fecha y hora programada.
     * @param observaciones notas u observaciones adicionales.
     */
    public Visita(int id, Cliente cliente, Inmueble inmueble, Agente agente,
                  LocalDateTime fechaHora, String observaciones) {
        this.id = id;
        this.cliente = cliente;
        this.inmueble = inmueble;
        this.agente = agente;
        this.fechaHora = fechaHora;
        this.observaciones = observaciones;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Inmueble getInmueble() {
        return inmueble;
    }

    public void setInmueble(Inmueble inmueble) {
        this.inmueble = inmueble;
    }

    public Agente getAgente() {
        return agente;
    }

    public void setAgente(Agente agente) {
        this.agente = agente;
    }

    public LocalDateTime getFechaHora() {
        return fechaHora;
    }

    public void setFechaHora(LocalDateTime fechaHora) {
        this.fechaHora = fechaHora;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    @Override
    public String toString() {
        String textoObs = (observaciones == null || observaciones.isEmpty()) ? "Sin observaciones" : observaciones;
        return "ID: " + id
                + " | Fecha y hora: " + fechaHora.format(FORMATO_FECHA_HORA)
                + " | Cliente: " + cliente.getNombreCompleto() + " (ID " + cliente.getId() + ")"
                + " | Inmueble: " + inmueble.getDireccion() + " (ID " + inmueble.getId() + ")"
                + " | Agente: " + agente.getNombreCompleto() + " (ID " + agente.getId() + ")"
                + " | Observaciones: " + textoObs;
    }
}
