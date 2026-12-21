package servicio;

import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import java.util.ArrayList;
import modelo.Cliente;
import util.Validador;

/**
 * Servicio encargado de la gestión CRUD de clientes en memoria.
 */
public class ClienteServicio {

    private final ArrayList<Cliente> clientes;
    private int siguienteId;

    /**
     * Inicializa el servicio con una lista vacía de clientes.
     */
    public ClienteServicio() {
        this.clientes = new ArrayList<>();
        this.siguienteId = 1;
    }

    /**
     * Crea y almacena un nuevo cliente tras validar sus datos.
     *
     * @param nombre            nombre del cliente.
     * @param apellidos         apellidos del cliente.
     * @param telefono          teléfono de contacto.
     * @param email             correo electrónico.
     * @param presupuestoMaximo presupuesto máximo disponible.
     * @param notas             notas o preferencias opcionales.
     * @return el cliente creado con su ID autoincremental.
     * @throws DatoInvalidoException si algún dato no supera la validación.
     */
    public Cliente crear(String nombre, String apellidos, String telefono, String email,
                         BigDecimal presupuestoMaximo, String notas) throws DatoInvalidoException {
        validarDatosCliente(nombre, apellidos, telefono, email, presupuestoMaximo);

        String notasLimpias = (notas == null) ? "" : notas.trim();
        Cliente cliente = new Cliente(
                siguienteId++,
                nombre.trim(),
                apellidos.trim(),
                telefono.trim(),
                email.trim(),
                presupuestoMaximo,
                notasLimpias
        );
        clientes.add(cliente);
        return cliente;
    }

    /**
     * Devuelve una lista con todos los clientes registrados.
     *
     * @return lista de clientes (vacía si no hay registros).
     */
    public ArrayList<Cliente> listarTodos() {
        return new ArrayList<>(clientes);
    }

    /**
     * Busca un cliente por su identificador único.
     *
     * @param id identificador del cliente.
     * @return el cliente encontrado o {@code null} si no existe.
     */
    public Cliente buscarPorId(int id) {
        for (Cliente cliente : clientes) {
            if (cliente.getId() == id) {
                return cliente;
            }
        }
        return null;
    }

    /**
     * Actualiza los datos de un cliente existente.
     *
     * @param id                identificador del cliente a actualizar.
     * @param nombre            nuevo nombre.
     * @param apellidos         nuevos apellidos.
     * @param telefono          nuevo teléfono.
     * @param email             nuevo correo electrónico.
     * @param presupuestoMaximo nuevo presupuesto máximo.
     * @param notas             nuevas notas.
     * @return el cliente actualizado.
     * @throws DatoInvalidoException si el cliente no existe o algún dato es inválido.
     */
    public Cliente actualizar(int id, String nombre, String apellidos, String telefono, String email,
                              BigDecimal presupuestoMaximo, String notas) throws DatoInvalidoException {
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            throw new DatoInvalidoException("No existe ningún cliente con ID " + id + ".");
        }

        validarDatosCliente(nombre, apellidos, telefono, email, presupuestoMaximo);

        cliente.setNombre(nombre.trim());
        cliente.setApellidos(apellidos.trim());
        cliente.setTelefono(telefono.trim());
        cliente.setEmail(email.trim());
        cliente.setPresupuestoMaximo(presupuestoMaximo);
        cliente.setNotas((notas == null) ? "" : notas.trim());
        return cliente;
    }

    /**
     * Elimina un cliente del sistema por su identificador.
     *
     * @param id identificador del cliente a eliminar.
     * @throws DatoInvalidoException si no existe ningún cliente con ese ID.
     */
    public void eliminar(int id) throws DatoInvalidoException {
        Cliente cliente = buscarPorId(id);
        if (cliente == null) {
            throw new DatoInvalidoException("No existe ningún cliente con ID " + id + ".");
        }
        clientes.remove(cliente);
    }

    private void validarDatosCliente(String nombre, String apellidos, String telefono,
                                     String email, BigDecimal presupuestoMaximo) throws DatoInvalidoException {
        Validador.validarTextoNoVacio(nombre, "nombre");
        Validador.validarTextoNoVacio(apellidos, "apellidos");
        Validador.validarTelefono(telefono);
        Validador.validarEmail(email);
        Validador.validarImportePositivo(presupuestoMaximo, "presupuesto máximo");
    }
}
