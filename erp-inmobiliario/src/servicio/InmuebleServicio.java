package servicio;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Agente;
import modelo.Inmueble;
import modelo.enums.EstadoInmueble;
import modelo.enums.TipoInmueble;
import util.Validador;

/**
 * Servicio encargado de la gestión CRUD y búsquedas de la cartera de inmuebles en memoria.
 */
public class InmuebleServicio {

    private final ArrayList<Inmueble> inmuebles;
    private final AgenteServicio agenteServicio;
    private int siguienteId;

    /**
     * Inicializa el servicio de inmuebles.
     *
     * @param agenteServicio servicio de agentes para resolver y validar el agente asignado.
     */
    public InmuebleServicio(AgenteServicio agenteServicio) {
        this.inmuebles = new ArrayList<>();
        this.agenteServicio = agenteServicio;
        this.siguienteId = 1;
    }

    /**
     * Da de alta un nuevo inmueble en estado {@link EstadoInmueble#DISPONIBLE}.
     *
     * @param direccion    dirección del inmueble.
     * @param ciudad       ciudad donde se ubica.
     * @param tipo         tipo de inmueble.
     * @param precio       precio del inmueble.
     * @param superficieM2 superficie en metros cuadrados.
     * @param idAgente     identificador del agente asignado.
     * @return el inmueble creado con su ID autoincremental.
     * @throws DatoInvalidoException si algún dato es inválido o el agente no existe.
     */
    public Inmueble crear(String direccion, String ciudad, TipoInmueble tipo,
                          BigDecimal precio, int superficieM2, int idAgente) throws DatoInvalidoException {
        Agente agente = validarDatosInmueble(direccion, ciudad, tipo, EstadoInmueble.DISPONIBLE,
                precio, superficieM2, idAgente);

        Inmueble inmueble = new Inmueble(
                siguienteId++,
                direccion.trim(),
                ciudad.trim(),
                tipo,
                EstadoInmueble.DISPONIBLE,
                precio,
                superficieM2,
                agente
        );
        inmuebles.add(inmueble);
        return inmueble;
    }

    /**
     * Devuelve una lista con todos los inmuebles registrados.
     *
     * @return lista de inmuebles (vacía si no hay registros).
     */
    public ArrayList<Inmueble> listarTodos() {
        return new ArrayList<>(inmuebles);
    }

    /**
     * Busca un inmueble por su identificador único.
     *
     * @param id identificador del inmueble.
     * @return el inmueble encontrado o {@code null} si no existe.
     */
    public Inmueble buscarPorId(int id) {
        for (Inmueble inmueble : inmuebles) {
            if (inmueble.getId() == id) {
                return inmueble;
            }
        }
        return null;
    }

    /**
     * Actualiza todos los datos de un inmueble existente.
     *
     * @param id           identificador del inmueble a actualizar.
     * @param direccion    nueva dirección.
     * @param ciudad       nueva ciudad.
     * @param tipo         nuevo tipo de inmueble.
     * @param estado       nuevo estado del inmueble.
     * @param precio       nuevo precio.
     * @param superficieM2 nueva superficie en metros cuadrados.
     * @param idAgente     identificador del agente asignado.
     * @return el inmueble actualizado.
     * @throws DatoInvalidoException si el inmueble no existe o algún dato es inválido.
     */
    public Inmueble actualizar(int id, String direccion, String ciudad, TipoInmueble tipo,
                               EstadoInmueble estado, BigDecimal precio, int superficieM2,
                               int idAgente) throws DatoInvalidoException {
        Inmueble inmueble = buscarPorId(id);
        if (inmueble == null) {
            throw new DatoInvalidoException("No existe ningún inmueble con ID " + id + ".");
        }

        Agente agente = validarDatosInmueble(direccion, ciudad, tipo, estado, precio, superficieM2, idAgente);

        inmueble.setDireccion(direccion.trim());
        inmueble.setCiudad(ciudad.trim());
        inmueble.setTipo(tipo);
        inmueble.setEstado(estado);
        inmueble.setPrecio(precio);
        inmueble.setSuperficieM2(superficieM2);
        inmueble.setAgenteAsignado(agente);
        return inmueble;
    }

    /**
     * Elimina un inmueble de la cartera por su identificador.
     *
     * @param id identificador del inmueble a eliminar.
     * @throws DatoInvalidoException si no existe ningún inmueble con ese ID.
     */
    public void eliminar(int id) throws DatoInvalidoException {
        Inmueble inmueble = buscarPorId(id);
        if (inmueble == null) {
            throw new DatoInvalidoException("No existe ningún inmueble con ID " + id + ".");
        }
        inmuebles.remove(inmueble);
    }

    /**
     * Filtra los inmuebles por su tipo.
     *
     * @param tipo tipo de inmueble buscado.
     * @return lista de inmuebles de ese tipo (vacía si no hay coincidencias).
     */
    public ArrayList<Inmueble> buscarPorTipo(TipoInmueble tipo) {
        ArrayList<Inmueble> resultado = new ArrayList<>();
        if (tipo == null) {
            return resultado;
        }
        for (Inmueble inmueble : inmuebles) {
            if (inmueble.getTipo() == tipo) {
                resultado.add(inmueble);
            }
        }
        return resultado;
    }

    /**
     * Filtra los inmuebles cuyo precio esté comprendido en un rango inclusivo.
     *
     * @param precioMinimo precio mínimo del rango.
     * @param precioMaximo precio máximo del rango.
     * @return lista de inmuebles dentro del rango indicado.
     * @throws DatoInvalidoException si el rango de precios no es válido.
     */
    public ArrayList<Inmueble> buscarPorRangoPrecio(BigDecimal precioMinimo, BigDecimal precioMaximo)
            throws DatoInvalidoException {
        Validador.validarRangoImportes(precioMinimo, precioMaximo);
        ArrayList<Inmueble> resultado = new ArrayList<>();
        for (Inmueble inmueble : inmuebles) {
            BigDecimal precio = inmueble.getPrecio();
            if (precio.compareTo(precioMinimo) >= 0 && precio.compareTo(precioMaximo) <= 0) {
                resultado.add(inmueble);
            }
        }
        return resultado;
    }

    /**
     * Filtra los inmuebles por su estado actual.
     *
     * @param estado estado del inmueble buscado.
     * @return lista de inmuebles en ese estado (vacía si no hay coincidencias).
     */
    public ArrayList<Inmueble> buscarPorEstado(EstadoInmueble estado) {
        ArrayList<Inmueble> resultado = new ArrayList<>();
        if (estado == null) {
            return resultado;
        }
        for (Inmueble inmueble : inmuebles) {
            if (inmueble.getEstado() == estado) {
                resultado.add(inmueble);
            }
        }
        return resultado;
    }

    private Agente validarDatosInmueble(String direccion, String ciudad, TipoInmueble tipo,
                                        EstadoInmueble estado, BigDecimal precio,
                                        int superficieM2, int idAgente) throws DatoInvalidoException {
        Validador.validarTextoNoVacio(direccion, "dirección");
        Validador.validarTextoNoVacio(ciudad, "ciudad");
        Validador.validarNoNulo(tipo, "tipo de inmueble");
        Validador.validarNoNulo(estado, "estado del inmueble");
        Validador.validarImportePositivo(precio, "precio");
        Validador.validarEnteroPositivo(superficieM2, "superficie (m2)");

        Agente agente = agenteServicio.buscarPorId(idAgente);
        if (agente == null) {
            throw new DatoInvalidoException("No existe ningún agente con ID " + idAgente + ".");
        }
        return agente;
    }
}
