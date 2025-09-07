import java.io.*;
import java.util.*;

/**
 * Clase encargada de generar archivos de prueba para el proyecto:
 * - Información de vendedores
 * - Información de productos
 * - Ventas por vendedor
 */
public class GenerateInfoFiles {

    // Listas de nombres y productos para generar datos aleatorios
    static String[] nombres = {"Camila", "Juan", "Sofía", "Mateo", "Valentina", "Andrés", "Laura"};
    static String[] apellidos = {"Gómez", "Rodríguez", "Martínez", "López", "Hernández", "Torres", "Ramírez"};
    static String[] productos = {"Café", "PanDulce", "Donas", "Capuchino", "Churros", "Malteada", "TortaNegra"};

    // Para evitar duplicados
    static Set<Long> idsGenerados = new HashSet<>();
    static Set<String> productosGenerados = new HashSet<>();

    public static void main(String[] args) {
        try {
            createSalesManInfoFile(5); // Genera archivo de vendedores
            createProductsFile(5);     // Genera archivo de productos

            // Genera archivos de ventas para cada vendedor
            for (int i = 0; i < 5; i++) {
                String nombre = nombres[new Random().nextInt(nombres.length)];
                String apellido = apellidos[new Random().nextInt(apellidos.length)];
                long id = generarIDUnico();
                createSalesMenFile(3, nombre + "_" + apellido, id);
            }

            System.out.println(" Archivos generados exitosamente.");
        } catch (Exception e) {
            System.out.println("❌ Error al generar archivos: " + e.getMessage());
        }
    }

    /**
     * Genera archivo con información de vendedores.
     * @param count Número de vendedores a generar
     */
    public static void createSalesManInfoFile(int count) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("salesmen_info.txt"));
        Random rand = new Random();

        for (int i = 0; i < count; i++) {
            String tipoDoc = "CC";
            long id = generarIDUnico();
            String nombre = nombres[rand.nextInt(nombres.length)];
            String apellido = apellidos[rand.nextInt(apellidos.length)];

            writer.write(tipoDoc + ";" + id + ";" + nombre + ";" + apellido);
            writer.newLine();
        }
        writer.close();
    }

    /**
     * Genera archivo con información de productos.
     * @param count Número de productos a generar
     */
    public static void createProductsFile(int count) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("products.txt"));
        Random rand = new Random();

        for (int i = 0; i < count; i++) {
            String idProd = "P" + (100 + i);
            String nombreProd;

            // Evita productos duplicados
            do {
                nombreProd = productos[rand.nextInt(productos.length)];
            } while (productosGenerados.contains(nombreProd));
            productosGenerados.add(nombreProd);

            double precio = 1000 + rand.nextInt(9000); // Precio entre 1000 y 9999

            writer.write(idProd + ";" + nombreProd + ";" + precio);
            writer.newLine();
        }
        writer.close();
    }

    /**
     * Genera archivo de ventas para un vendedor específico.
     * @param salesCount Número de ventas a generar
     * @param name Nombre del archivo (basado en nombre del vendedor)
     * @param id ID del vendedor
     */
    public static void createSalesMenFile(int salesCount, String name, long id) throws IOException {
        BufferedWriter writer = new BufferedWriter(new FileWriter("ventas_" + name + ".txt"));
        writer.write("CC;" + id);
        writer.newLine();

        Random rand = new Random();
        for (int i = 0; i < salesCount; i++) {
            String idProd = "P" + (100 + rand.nextInt(productosGenerados.size()));
            int cantidad = 1 + rand.nextInt(10); // Cantidad entre 1 y 10

            writer.write(idProd + ";" + cantidad + ";");
            writer.newLine();
        }
        writer.close();
    }

    /**
     * Genera un ID único para evitar duplicados.
     * @return ID aleatorio no repetido
     */
    public static long generarIDUnico() {
        Random rand = new Random();
        long id;
        do {
            id = 10000000L + rand.nextInt(90000000);
        } while (idsGenerados.contains(id));
        idsGenerados.add(id);
        return id;
    }
}




/**
 *
 * @author Elizabeth
 */

    

