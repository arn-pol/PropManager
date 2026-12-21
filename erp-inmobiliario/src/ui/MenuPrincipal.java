package ui;

import util.Entrada;

/**
 * Menú principal de consola de PropManager.
 */
public class MenuPrincipal {

    private final MenuClientes menuClientes;
    private final MenuAgentes menuAgentes;
    private final MenuInmuebles menuInmuebles;
    private final MenuVisitas menuVisitas;
    private final MenuContratos menuContratos;

    /**
     * Crea el menú principal conectando los submenús de cada módulo.
     *
     * @param menuClientes  menú de gestión de clientes.
     * @param menuAgentes   menú de gestión de agentes.
     * @param menuInmuebles menú de gestión de inmuebles.
     * @param menuVisitas   menú de gestión de visitas.
     * @param menuContratos menú de gestión de contratos.
     */
    public MenuPrincipal(MenuClientes menuClientes, MenuAgentes menuAgentes,
                         MenuInmuebles menuInmuebles, MenuVisitas menuVisitas,
                         MenuContratos menuContratos) {
        this.menuClientes = menuClientes;
        this.menuAgentes = menuAgentes;
        this.menuInmuebles = menuInmuebles;
        this.menuVisitas = menuVisitas;
        this.menuContratos = menuContratos;
    }

    /**
     * Inicia el bucle principal de navegación en consola.
     */
    public void mostrar() {
        int opcion;
        do {
            System.out.println("\n==========================================");
            System.out.println("     PROPMANAGER - ERP Y CRM INMOBILIARIO ");
            System.out.println("==========================================");
            System.out.println("1. Gestión de Clientes");
            System.out.println("2. Gestión de Agentes");
            System.out.println("3. Gestión de Inmuebles");
            System.out.println("4. Gestión de Visitas");
            System.out.println("5. Gestión de Contratos");
            System.out.println("0. Salir");

            opcion = Entrada.leerOpcionMenu("Selecciona una opción: ", 0, 5);
            switch (opcion) {
                case 1:
                    menuClientes.mostrar();
                    break;
                case 2:
                    menuAgentes.mostrar();
                    break;
                case 3:
                    menuInmuebles.mostrar();
                    break;
                case 4:
                    menuVisitas.mostrar();
                    break;
                case 5:
                    menuContratos.mostrar();
                    break;
                case 0:
                    System.out.println("Saliendo de PropManager. ¡Hasta pronto!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
    }
}
