package modelo;

import java.math.BigDecimal;
import modelo.enums.EstadoInmueble;
import modelo.enums.TipoInmueble;

/**
 * Representa un inmueble gestionado en la cartera de la inmobiliaria.
 */
public class Inmueble {

    private int id;
    private String direccion;
    private String ciudad;
    private TipoInmueble tipo;
    private EstadoInmueble estado;
    private BigDecimal precio;
    private int superficieM2;
    private Agente agenteAsignado;

    /**
     * Crea un nuevo inmueble.
     *
     * @param id             identificador único.
     * @param direccion      dirección postal del inmueble.
     * @param ciudad         ciudad donde se ubica.
     * @param tipo           tipo de inmueble.
     * @param estado         estado actual en cartera.
     * @param precio         precio del inmueble.
     * @param superficieM2   superficie en metros cuadrados.
     * @param agenteAsignado agente responsable del inmueble.
     */
    public Inmueble(int id, String direccion, String ciudad, TipoInmueble tipo,
                    EstadoInmueble estado, BigDecimal precio, int superficieM2,
                    Agente agenteAsignado) {
        this.id = id;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.tipo = tipo;
        this.estado = estado;
        this.precio = precio;
        this.superficieM2 = superficieM2;
        this.agenteAsignado = agenteAsignado;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public TipoInmueble getTipo() {
        return tipo;
    }

    public void setTipo(TipoInmueble tipo) {
        this.tipo = tipo;
    }

    public EstadoInmueble getEstado() {
        return estado;
    }

    public void setEstado(EstadoInmueble estado) {
        this.estado = estado;
    }

    public BigDecimal getPrecio() {
        return precio;
    }

    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getSuperficieM2() {
        return superficieM2;
    }

    public void setSuperficieM2(int superficieM2) {
        this.superficieM2 = superficieM2;
    }

    public Agente getAgenteAsignado() {
        return agenteAsignado;
    }

    public void setAgenteAsignado(Agente agenteAsignado) {
        this.agenteAsignado = agenteAsignado;
    }

    @Override
    public String toString() {
        String infoAgente = (agenteAsignado != null)
                ? agenteAsignado.getNombreCompleto() + " (ID " + agenteAsignado.getId() + ")"
                : "Sin asignar";
        return "ID: " + id
                + " | " + tipo
                + " | Estado: " + estado
                + " | Dirección: " + direccion + ", " + ciudad
                + " | Precio: " + precio + " €"
                + " | Superficie: " + superficieM2 + " m2"
                + " | Agente: " + infoAgente;
    }
}
