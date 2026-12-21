package modelo;

/**
 * Clase base abstracta que representa a una persona en el sistema.
 */
public abstract class Persona {

    private int id;
    private String nombre;
    private String apellidos;
    private String telefono;
    private String email;

    /**
     * Crea una persona con sus datos identificativos básicos.
     *
     * @param id        identificador único.
     * @param nombre    nombre de pila.
     * @param apellidos apellidos de la persona.
     * @param telefono  teléfono de contacto.
     * @param email     correo electrónico.
     */
    public Persona(int id, String nombre, String apellidos, String telefono, String email) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellidos() {
        return apellidos;
    }

    public void setApellidos(String apellidos) {
        this.apellidos = apellidos;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Devuelve el nombre completo concatenando nombre y apellidos.
     *
     * @return nombre completo.
     */
    public String getNombreCompleto() {
        return nombre + " " + apellidos;
    }

    @Override
    public String toString() {
        return "ID: " + id
                + " | Nombre: " + getNombreCompleto()
                + " | Teléfono: " + telefono
                + " | Email: " + email;
    }
}
