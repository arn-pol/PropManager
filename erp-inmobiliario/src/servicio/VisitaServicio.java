package servicio;

import excepciones.DatoInvalidoException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import modelo.Agente;
import modelo.Cliente;
import modelo.Inmueble;
import modelo.Visita;
import modelo.enums.EstadoInmueble;
import util.Validador;

/**
 * Servicio encargado de programar y consultar las visitas de clientes a inmuebles.
 */
public class VisitaServicio {

    private final ArrayList<Visita> visitas;
    private final ClienteServicio clienteServicio;
    private final InmuebleServicio inmuebleServicio;
    private final AgenteServicio agenteServicio;
    private int siguienteId;

    /**
     * Inicializa el servicio de visitas con sus servicios dependientes.
     *
     * @param clienteServicio  servicio de clientes.
     * @param inmuebleServicio servicio de inmuebles.
     * @param agenteServicio   servicio de agentes.
     */
    public VisitaServicio(ClienteServicio clienteServicio, InmuebleServicio inmuebleServicio,
                          AgenteServicio agenteServicio) {
        this.visitas = new ArrayList<>();
        this.clienteServicio = clienteServicio;
        this.inmuebleServicio = inmuebleServicio;
        this.agenteServicio = agenteServicio;
        this.siguienteId = 1;
    }

    /**
     * Programa una nueva visita validando que el cliente, el inmueble y el agente existan,
     * y que el inmueble no esté vendido ni alquilado.
     *
     * @param idCliente     identificador del cliente visitante.
     * @param idInmueble    identificador del inmueble a visitar.
     * @param idAgente      identificador del agente encargado.
     * @param fechaHora     fecha y hora de la visita.
     * @param observaciones notas opcionales sobre la visita.
     * @return la visita creada con su ID autoincremental.
     * @throws DatoInvalidoException si alguna referencia o regla de negocio falla.
     */
    public Visita programar(int idCliente, int idInmueble, int idAgente,
                            LocalDateTime fechaHora, String observaciones) throws DatoInvalidoException {
        Cliente cliente = clienteServicio.buscarPorId(idCliente);
        if (cliente == null) {
            throw new DatoInvalidoException("No existe ningún cliente con ID " + idCliente + ".");
        }

        Inmueble inmueble = inmuebleServicio.buscarPorId(idInmueble);
        if (inmueble == null) {
            throw new DatoInvalidoException("No existe ningún inmueble con ID " + idInmueble + ".");
        }
        if (inmueble.getEstado() == EstadoInmueble.VENDIDO || inmueble.getEstado() == EstadoInmueble.ALQUILADO) {
            throw new DatoInvalidoException("No se puede programar una visita para un inmueble ya "
                    + inmueble.getEstado().getDescripcion().toLowerCase() + ".");
        }

        Agente agente = agenteServicio.buscarPorId(idAgente);
        if (agente == null) {
            throw new DatoInvalidoException("No existe ningún agente con ID " + idAgente + ".");
        }

        Validador.validarNoNulo(fechaHora, "fecha y hora");

        String obsLimpias = (observaciones == null) ? "" : observaciones.trim();
        Visita visita = new Visita(
                siguienteId++,
                cliente,
                inmueble,
                agente,
                fechaHora,
                obsLimpias
        );
        visitas.add(visita);
        return visita;
    }

    /**
     * Devuelve una lista con todas las visitas registradas.
     *
     * @return lista de visitas (vacía si no hay registros).
     */
    public ArrayList<Visita> listarTodas() {
        return new ArrayList<>(visitas);
    }

    /**
     * Busca una visita por su identificador único.
     *
     * @param id identificador de la visita.
     * @return la visita encontrada o {@code null} si no existe.
     */
    public Visita buscarPorId(int id) {
        for (Visita visita : visitas) {
            if (visita.getId() == id) {
                return visita;
            }
        }
        return null;
    }

    /**
     * Lista las visitas filtradas por cliente.
     *
     * @param idCliente identificador del cliente.
     * @return lista de visitas asociadas al cliente (vacía si no tiene).
     */
    public ArrayList<Visita> listarPorCliente(int idCliente) {
        ArrayList<Visita> resultado = new ArrayList<>();
        for (Visita visita : visitas) {
            if (visita.getCliente().getId() == idCliente) {
                resultado.add(visita);
            }
        }
        return resultado;
    }

    /**
     * Lista las visitas filtradas por inmueble.
     *
     * @param idInmueble identificador del inmueble.
     * @return lista de visitas asociadas al inmueble (vacía si no tiene).
     */
    public ArrayList<Visita> listarPorInmueble(int idInmueble) {
        ArrayList<Visita> resultado = new ArrayList<>();
        for (Visita visita : visitas) {
            if (visita.getInmueble().getId() == idInmueble) {
                resultado.add(visita);
            }
        }
        return resultado;
    }
}
