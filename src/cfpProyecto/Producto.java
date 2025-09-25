package cfpProyecto;

/**
 * Representa un producto disponible para la venta.
 * Contiene su ID, nombre y precio por unidad.
 * 
 * @author Elizabeth Graciano Vasquez
 * @version 1.0
 */
public class Producto {
    private String id;
    private String nombre;
    private double precio;

    /**
     * Constructor del producto.
     * 
     * @param id ID único del producto
     * @param nombre Nombre del producto
     * @param precio Precio por unidad
     */
    public Producto(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    // Getters
    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }

    // Setters
    public void setId(String id) { this.id = id; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
}
