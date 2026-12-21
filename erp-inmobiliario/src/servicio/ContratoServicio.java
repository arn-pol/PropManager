package servicio;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import modelo.Cliente;
import modelo.Contrato;
import modelo.Inmueble;
import modelo.enums.EstadoInmueble;
import modelo.enums.TipoOperacion;
import util.Validador;

/**
 * Servicio encargado de formalizar y consultar contratos de venta y alquiler.
 */
public class ContratoServicio {

    private final ArrayList<Contrato> contratos;
    private final ClienteServicio clienteServicio;
    private final InmuebleServicio inmuebleServicio;
    private int siguienteId;

    /**
     * Inicializa el servicio de contratos con sus servicios dependientes.
     *
     * @param clienteServicio  servicio de clientes.
     * @param inmuebleServicio servicio de inmuebles.
     */
    public ContratoServicio(ClienteServicio clienteServicio, InmuebleServicio inmuebleServicio) {
        this.contratos = new ArrayList<>();
        this.clienteServicio = clienteServicio;
        this.inmuebleServicio = inmuebleServicio;
        this.siguienteId = 1;
    }

    /**
     * Crea un contrato de venta o alquiler y actualiza automáticamente el estado del inmueble:
     * {@link EstadoInmueble#VENDIDO} si es venta o {@link EstadoInmueble#ALQUILADO} si es alquiler.
     *
     * @param idCliente     identificador del cliente firmante.
     * @param idInmueble    identificador del inmueble objeto del contrato.
     * @param tipoOperacion tipo de operación (venta o alquiler).
     * @param precioFinal   precio final acordado.
     * @param fecha         fecha de formalización del contrato.
     * @return el contrato creado con su ID autoincremental.
     * @throws DatoInvalidoException si algún dato es inválido o el inmueble ya está vendido o alquilado.
     */
    public Contrato crear(int idCliente, int idInmueble, TipoOperacion tipoOperacion,
                          BigDecimal precioFinal, LocalDate fecha) throws DatoInvalidoException {
        Cliente cliente = clienteServicio.buscarPorId(idCliente);
        if (cliente == null) {
            throw new DatoInvalidoException("No existe ningún cliente con ID " + idCliente + ".");
        }

        Inmueble inmueble = inmuebleServicio.buscarPorId(idInmueble);
        if (inmueble == null) {
            throw new DatoInvalidoException("No existe ningún inmueble con ID " + idInmueble + ".");
        }

        if (inmueble.getEstado() == EstadoInmueble.VENDIDO || inmueble.getEstado() == EstadoInmueble.ALQUILADO) {
            throw new DatoInvalidoException("No se puede formalizar un contrato: el inmueble con ID "
                    + idInmueble + " ya está " + inmueble.getEstado().getDescripcion().toLowerCase() + ".");
        }

        Validador.validarNoNulo(tipoOperacion, "tipo de operación");
        Validador.validarImportePositivo(precioFinal, "precio final");
        Validador.validarNoNulo(fecha, "fecha del contrato");

        Contrato contrato = new Contrato(
                siguienteId++,
                cliente,
                inmueble,
                tipoOperacion,
                precioFinal,
                fecha
        );
        contratos.add(contrato);

        if (tipoOperacion == TipoOperacion.VENTA) {
            inmueble.setEstado(EstadoInmueble.VENDIDO);
        } else {
            inmueble.setEstado(EstadoInmueble.ALQUILADO);
        }

        return contrato;
    }

    /**
     * Devuelve una lista con todos los contratos registrados.
     *
     * @return lista de contratos (vacía si no hay registros).
     */
    public ArrayList<Contrato> listarTodos() {
        return new ArrayList<>(contratos);
    }

    /**
     * Busca un contrato por su identificador único.
     *
     * @param id identificador del contrato.
     * @return el contrato encontrado o {@code null} si no existe.
     */
    public Contrato buscarPorId(int id) {
        for (Contrato contrato : contratos) {
            if (contrato.getId() == id) {
                return contrato;
            }
        }
        return null;
    }
}
