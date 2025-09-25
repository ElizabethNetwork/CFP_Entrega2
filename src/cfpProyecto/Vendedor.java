package cfpProyecto;

/**
 * Representa un vendedor con su información personal.
 * Incluye tipo de documento, número, nombre y apellido.
 * 
 * @author Elizabeth Graciano Vasquez
 * @version 1.0
 */
public class Vendedor {
    private String tipoDoc;
    private long id;
    private String nombre;
    private String apellido;

    /**
     * Constructor del vendedor.
     * 
     * @param tipoDoc Tipo de documento (ej. CC)
     * @param id Número de documento
     * @param nombre Nombre del vendedor
     * @param apellido Apellido del vendedor
     */
    public Vendedor(String tipoDoc, long id, String nombre, String apellido) {
        this.tipoDoc = tipoDoc;
        this.id = id;
        this.nombre = nombre;
        this.apellido = apellido;
    }

    // Getters
    public String getTipoDoc() { return tipoDoc; }
    public long getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }

    // Setters
    public void setTipoDoc(String tipoDoc) { this.tipoDoc = tipoDoc; }
    public void setId(long id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setApellido(String apellido) { this.apellido = apellido; }
}
