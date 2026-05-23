import java.io.*;
import java.util.*;

// Sistema completo de inventario con serialización
class SistemaInventario {
    public static void main(String[] args) {
        // 1. Crear inventario
        Inventario inventario = new Inventario();
        inventario.agregarProducto(new Producto("Laptop", 1200.0, 10));
        inventario.agregarProducto(new Producto("Mouse", 25.0, 50));
        
        // 2. Serializar
        try (ObjectOutputStream oos = new ObjectOutputStream(
                new FileOutputStream("inventario.bin"))) {
            oos.writeObject(inventario);
            System.out.println("Inventario guardado");
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        // 3. Deserializar
        try (ObjectInputStream ois = new ObjectInputStream(
                new FileInputStream("inventario.bin"))) {
            Inventario cargado = (Inventario) ois.readObject();
            System.out.println("Inventario cargado: " + cargado);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}

class Inventario implements Serializable {
    private static final long serialVersionUID = 1L;
    private List<Producto> productos = new ArrayList<>();
    private transient double valorTotal; // Calculado, no serializado
    
    public void agregarProducto(Producto p) {
        productos.add(p);
        calcularValorTotal();
    }
    
    private void calcularValorTotal() {
        valorTotal = productos.stream()
            .mapToDouble(Producto::getValorInventario)
            .sum();
    }
    
    private void writeObject(ObjectOutputStream out) throws IOException {
        out.defaultWriteObject();
    }
    
    private void readObject(ObjectInputStream in) throws IOException, ClassNotFoundException {
        in.defaultReadObject();
        calcularValorTotal(); // Recalcula al cargar
    }
    
    @Override
    public String toString() {
        return String.format("Inventario{productos=%s, valorTotal=%.2f}", productos, valorTotal);
    }
}

class Producto implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private double precio;
    private int cantidad;
    
    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }
    
    public double getValorInventario() {
        return precio * cantidad;
    }
    
    @Override
    public String toString() {
        return String.format("Producto{%s, $%.2f, %d}", nombre, precio, cantidad);
    }
}