// Proyecto Final: Sistema de Gestion de Inventarios
// Aplicacion de clases abstractas, herencia, interfaces y polimorfismo.

interface Inventariable {
    void mostrarInformacion();
}

// Clase abstracta que representa un producto general
abstract class Producto implements Inventariable {
    protected String nombre;
    protected double precio;
    protected int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

    // Metodo abstracto para mostrar informacion
    public abstract void mostrarInformacion();
}

// Subclase para productos electronicos
class Electronico extends Producto {

    public Electronico(String nombre, double precio, int cantidad) {
        super(nombre, precio, cantidad);
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- ELECTRONICO ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
    }
}

// Subclase para alimentos
class Alimento extends Producto {
    private String fechaCaducidad;

    public Alimento(String nombre, double precio, int cantidad,
                    String fechaCaducidad) {
        super(nombre, precio, cantidad);
        this.fechaCaducidad = fechaCaducidad;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- ALIMENTO ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Caducidad: " + fechaCaducidad);
    }
}

// Subclase para ropa
class Ropa extends Producto {
    private String talla;

    public Ropa(String nombre, double precio, int cantidad, String talla) {
        super(nombre, precio, cantidad);
        this.talla = talla;
    }

    @Override
    public void mostrarInformacion() {
        System.out.println("--- ROPA ---");
        System.out.println("Nombre: " + nombre);
        System.out.println("Precio: $" + precio);
        System.out.println("Cantidad: " + cantidad);
        System.out.println("Talla: " + talla);
    }
}

// Programa principal
class Main {
    public static void main(String[] args) {

        // Creacion de objetos de diferentes tipos de productos
        Producto[] productos = {
            new Electronico("Laptop", 15000, 5),
            new Alimento("Leche", 30, 20, "10/12/2026"),
            new Ropa("Playera", 250, 10, "M")
        };

        // Aplicacion del polimorfismo
        // Se utiliza el mismo metodo para diferentes objetos
        for (Producto producto : productos) {
            producto.mostrarInformacion();
            System.out.println();
        }
    }
}