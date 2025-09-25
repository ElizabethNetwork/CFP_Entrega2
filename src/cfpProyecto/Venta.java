package cfpProyecto;

/**
 * Representa una venta realizada por un vendedor.
 * Contiene el ID del producto vendido y la cantidad.
 * 
 * @author TuNombre
 * @version 1.0
 */
public class Venta {
    private String idProducto;
    private int cantidad;

    /**
     * Constructor de la venta.
     * 
     * @param idProducto ID del producto vendido
     * @param cantidad Cantidad vendida
     */
    public Venta(String idProducto, int cantidad) {
        this.idProducto = idProducto;
        this.cantidad = cantidad;
    }

    // Getters
    public String getIdProducto() { return idProducto; }
    public int getCantidad() { return cantidad; }

    // Setters
    public void setIdProducto(String idProducto) { this.idProducto = idProducto; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
}
