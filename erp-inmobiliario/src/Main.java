import excepciones.DatoInvalidoException;
import java.math.BigDecimal;
import modelo.enums.TipoInmueble;
import servicio.AgenteServicio;
import servicio.ClienteServicio;
import servicio.ContratoServicio;
import servicio.InmuebleServicio;
import servicio.VisitaServicio;
import ui.MenuAgentes;
import ui.MenuClientes;
import ui.MenuContratos;
import ui.MenuInmuebles;
import ui.MenuPrincipal;
import ui.MenuVisitas;

/**
 * Punto de entrada de la aplicación de consola PropManager.
 */
public class Main {

    /**
     * Inicializa los servicios, carga datos de prueba iniciales y arranca el menú principal.
     *
     * @param args argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        ClienteServicio clienteServicio = new ClienteServicio();
        AgenteServicio agenteServicio = new AgenteServicio();
        InmuebleServicio inmuebleServicio = new InmuebleServicio(agenteServicio);
        VisitaServicio visitaServicio = new VisitaServicio(clienteServicio, inmuebleServicio, agenteServicio);
        ContratoServicio contratoServicio = new ContratoServicio(clienteServicio, inmuebleServicio);

        cargarDatosPrueba(agenteServicio, clienteServicio, inmuebleServicio);

        MenuClientes menuClientes = new MenuClientes(clienteServicio);
        MenuAgentes menuAgentes = new MenuAgentes(agenteServicio);
        MenuInmuebles menuInmuebles = new MenuInmuebles(inmuebleServicio);
        MenuVisitas menuVisitas = new MenuVisitas(visitaServicio);
        MenuContratos menuContratos = new MenuContratos(contratoServicio);

        MenuPrincipal menuPrincipal = new MenuPrincipal(
                menuClientes, menuAgentes, menuInmuebles, menuVisitas, menuContratos
        );
        menuPrincipal.mostrar();
    }

    private static void cargarDatosPrueba(AgenteServicio agenteServicio,
                                          ClienteServicio clienteServicio,
                                          InmuebleServicio inmuebleServicio) {
        try {
            // 2 agentes iniciales
            agenteServicio.crear(
                    "Laura", "Gómez Pérez", "600111222", "laura.gomez@propmanager.es",
                    "AG-001", new BigDecimal("3.50")
            );
            agenteServicio.crear(
                    "Javier", "Martín López", "600333444", "javier.martin@propmanager.es",
                    "AG-002", new BigDecimal("4.00")
            );

            // 2 clientes iniciales
            clienteServicio.crear(
                    "Carlos", "Ruiz Sánchez", "611222333", "carlos.ruiz@correo.es",
                    new BigDecimal("260000"), "Busca piso céntrico con buena luz"
            );
            clienteServicio.crear(
                    "Elena", "Fernández Díaz", "622333444", "elena.fernandez@correo.es",
                    new BigDecimal("180000"), "Interesada en local comercial o vivienda pequeña"
            );

            // 3 inmuebles iniciales
            inmuebleServicio.crear(
                    "Calle Mayor 14, 3ºB", "Madrid", TipoInmueble.PISO,
                    new BigDecimal("245000"), 92, 1
            );
            inmuebleServicio.crear(
                    "Avenida del Parque 28", "Valencia", TipoInmueble.CASA,
                    new BigDecimal("310000"), 145, 1
            );
            inmuebleServicio.crear(
                    "Calle Comercio 7, Bajo", "Sevilla", TipoInmueble.LOCAL,
                    new BigDecimal("135000"), 78, 2
            );
        } catch (DatoInvalidoException e) {
            System.out.println("Aviso: no se pudieron cargar los datos de prueba iniciales: " + e.getMessage());
        }
    }
}
