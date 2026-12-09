package cafepedido;

// Clase abstracta base para Bebida y Alimento
public abstract class Producto implements Preparable, Personalizable {
    // Atributos privados 
    private final String id;
    private String nombre;
    private double precioBase;
    private int vendidos;

    public Producto(String id, String nombre, double precioBase) {
        // Excepción para datos inválidos al crear el objeto
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("El ID del producto no puede ir vacío.");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del producto no puede ir vacío.");
        }
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        }
        // trim() quita espacios  y toUpperCase() deja el ID en mayúsculas
        this.id = id.trim().toUpperCase();
        this.nombre = nombre.trim();
        this.precioBase = precioBase;
        this.vendidos = 0;
    }

    public String getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecioBase() {
        return precioBase;
    }

    public int getVendidos() {
        return vendidos;
    }

    // Setter con validación para no permitir precios en cero o negativos
    public void setPrecioBase(double precioBase) {
        if (precioBase <= 0) {
            throw new IllegalArgumentException("El precio base debe ser mayor a 0.");
        }
        this.precioBase = precioBase;
    }

    public void sumarVendidos(int cant) {
        if (cant <= 0) {
            throw new IllegalArgumentException("La cantidad vendida debe ser mayor a 0.");
        }
        this.vendidos += cant;
    }

    // Método abstracto cada tipo de producto calcula su total 
    public abstract double calcularTotal(int cant, boolean extra);

    // texto del producto 
    public String ficha() {
        return "[" + id + "] " + nombre + " ($" + precioBase + " base) | Vendidos: " + vendidos;
    }
}
