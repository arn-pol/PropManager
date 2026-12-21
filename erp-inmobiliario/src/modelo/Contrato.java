package modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import modelo.enums.TipoOperacion;

/**
 * Representa un contrato de venta o alquiler formalizado en la inmobiliaria.
 */
public class Contrato {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private int id;
    private Cliente cliente;
    private Inmueble inmueble;
    private TipoOperacion tipoOperacion;
    private BigDecimal precioFinal;
    private LocalDate fecha;

    /**
     * Crea un nuevo contrato inmobiliario.
     *
     * @param id            identificador único.
     * @param cliente       cliente firmante.
     * @param inmueble      inmueble objeto del contrato.
     * @param tipoOperacion tipo de operación (venta o alquiler).
     * @param precioFinal   importe final acordado.
     * @param fecha         fecha de formalización del contrato.
     */
    public Contrato(int id, Cliente cliente, Inmueble inmueble, TipoOperacion tipoOperacion,
                    BigDecimal precioFinal, LocalDate fecha) {
        this.id = id;
        this.cliente = cliente;
        this.inmueble = inmueble;
        this.tipoOperacion = tipoOperacion;
        this.precioFinal = precioFinal;
        this.fecha = fecha;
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

    public TipoOperacion getTipoOperacion() {
        return tipoOperacion;
    }

    public void setTipoOperacion(TipoOperacion tipoOperacion) {
        this.tipoOperacion = tipoOperacion;
    }

    public BigDecimal getPrecioFinal() {
        return precioFinal;
    }

    public void setPrecioFinal(BigDecimal precioFinal) {
        this.precioFinal = precioFinal;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Operación: " + tipoOperacion
                + " | Fecha: " + fecha.format(FORMATO_FECHA)
                + " | Cliente: " + cliente.getNombreCompleto() + " (ID " + cliente.getId() + ")"
                + " | Inmueble: " + inmueble.getDireccion() + ", " + inmueble.getCiudad() + " (ID " + inmueble.getId() + ")"
                + " | Precio final: " + precioFinal + " €";
    }
}
