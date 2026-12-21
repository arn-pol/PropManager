package servicio;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Agente;
import util.Validador;

/**
 * Servicio encargado de la gestión CRUD de agentes comerciales en memoria.
 */
public class AgenteServicio {

    private final ArrayList<Agente> agentes;
    private int siguienteId;

    /**
     * Inicializa el servicio con una lista vacía de agentes.
     */
    public AgenteServicio() {
        this.agentes = new ArrayList<>();
        this.siguienteId = 1;
    }

    /**
     * Crea y almacena un nuevo agente comercial tras validar sus datos
     * y comprobar que el código de agente no esté repetido.
     *
     * @param nombre             nombre del agente.
     * @param apellidos          apellidos del agente.
     * @param telefono           teléfono de contacto.
     * @param email              correo electrónico.
     * @param codigoAgente       código interno único del agente.
     * @param comisionPorcentaje porcentaje de comisión (entre 0 y 100).
     * @return el agente creado con su ID autoincremental.
     * @throws DatoInvalidoException si algún dato es inválido o el código ya existe.
     */
    public Agente crear(String nombre, String apellidos, String telefono, String email,
                        String codigoAgente, BigDecimal comisionPorcentaje) throws DatoInvalidoException {
        validarDatosAgente(nombre, apellidos, telefono, email, codigoAgente, comisionPorcentaje);
        String codigoNormalizado = codigoAgente.trim().toUpperCase();

        if (existeCodigoAgente(codigoNormalizado, -1)) {
            throw new DatoInvalidoException("Ya existe un agente con el código '" + codigoNormalizado + "'.");
        }

        Agente agente = new Agente(
                siguienteId++,
                nombre.trim(),
                apellidos.trim(),
                telefono.trim(),
                email.trim(),
                codigoNormalizado,
                comisionPorcentaje
        );
        agentes.add(agente);
        return agente;
    }

    /**
     * Devuelve una lista con todos los agentes registrados.
     *
     * @return lista de agentes (vacía si no hay registros).
     */
    public ArrayList<Agente> listarTodos() {
        return new ArrayList<>(agentes);
    }

    /**
     * Busca un agente por su identificador único.
     *
     * @param id identificador del agente.
     * @return el agente encontrado o {@code null} si no existe.
     */
    public Agente buscarPorId(int id) {
        for (Agente agente : agentes) {
            if (agente.getId() == id) {
                return agente;
            }
        }
        return null;
    }

    /**
     * Actualiza los datos de un agente existente.
     *
     * @param id                 identificador del agente a modificar.
     * @param nombre             nuevo nombre.
     * @param apellidos          nuevos apellidos.
     * @param telefono           nuevo teléfono.
     * @param email              nuevo correo electrónico.
     * @param codigoAgente       nuevo código de agente.
     * @param comisionPorcentaje nuevo porcentaje de comisión.
     * @return el agente actualizado.
     * @throws DatoInvalidoException si el agente no existe o algún dato es inválido.
     */
    public Agente actualizar(int id, String nombre, String apellidos, String telefono, String email,
                             String codigoAgente, BigDecimal comisionPorcentaje) throws DatoInvalidoException {
        Agente agente = buscarPorId(id);
        if (agente == null) {
            throw new DatoInvalidoException("No existe ningún agente con ID " + id + ".");
        }

        validarDatosAgente(nombre, apellidos, telefono, email, codigoAgente, comisionPorcentaje);
        String codigoNormalizado = codigoAgente.trim().toUpperCase();

        if (existeCodigoAgente(codigoNormalizado, id)) {
            throw new DatoInvalidoException("Ya existe otro agente con el código '" + codigoNormalizado + "'.");
        }

        agente.setNombre(nombre.trim());
        agente.setApellidos(apellidos.trim());
        agente.setTelefono(telefono.trim());
        agente.setEmail(email.trim());
        agente.setCodigoAgente(codigoNormalizado);
        agente.setComisionPorcentaje(comisionPorcentaje);
        return agente;
    }

    /**
     * Elimina un agente del sistema por su identificador.
     *
     * @param id identificador del agente a eliminar.
     * @throws DatoInvalidoException si no existe ningún agente con ese ID.
     */
    public void eliminar(int id) throws DatoInvalidoException {
        Agente agente = buscarPorId(id);
        if (agente == null) {
            throw new DatoInvalidoException("No existe ningún agente con ID " + id + ".");
        }
        agentes.remove(agente);
    }

    private void validarDatosAgente(String nombre, String apellidos, String telefono, String email,
                                    String codigoAgente, BigDecimal comisionPorcentaje) throws DatoInvalidoException {
        Validador.validarTextoNoVacio(nombre, "nombre");
        Validador.validarTextoNoVacio(apellidos, "apellidos");
        Validador.validarTelefono(telefono);
        Validador.validarEmail(email);
        Validador.validarTextoNoVacio(codigoAgente, "código de agente");
        Validador.validarPorcentaje(comisionPorcentaje, "comisión");
    }

    private boolean existeCodigoAgente(String codigoNormalizado, int idExcluido) {
        for (Agente agente : agentes) {
            if (agente.getId() != idExcluido && agente.getCodigoAgente().equalsIgnoreCase(codigoNormalizado)) {
                return true;
            }
        }
        return false;
    }
}
