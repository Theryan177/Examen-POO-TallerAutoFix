package examen2;

import java.util.ArrayList;
import java.util.List;

// Creamos una excepción propia del negocio  Esto sirve para cumplir con la regla 
// de que las cancelaciones fuera de plazo deben distinguirse de cualquier otro error
class CancelacionFueraDePlazoException extends Exception {
    public CancelacionFueraDePlazoException(String mensaje) {
        super(mensaje);
    }
}

// Esta es la interfaz principal  Todas las ventas del taller 
// están obligadas a tener estos métodos para que podamos guardarlas juntas en una sola lista
interface Venta {
    String getFolio();
    String getCliente();
    String getTipoNombre();
    double getCobro();
}

// Esta otra interfaz solo la implementan las ventas que si se pueden cancelar 
// (Afinación, Frenos y Refacción) Como Diagnóstico no la implementa, se queda fuera
interface Cancelable {
    double cancelar(int horasFaltantes) throws CancelacionFueraDePlazoException;
}

// Clase Afinación: cumple con Venta y Cancelable
class Afinacion implements Venta, Cancelable {
    private String folio;
    private String cliente;
    private int litrosAceite;
    private double cobro;

    // Constructor: aquí validamos que los datos sean correctos antes de crear el objeto. 
    // Si algo está mal, lanzamos un error para que no entre al sistema.
    public Afinacion(String folio, String cliente, int litrosAceite) throws IllegalArgumentException {
        if (folio == null || folio.isEmpty()) throw new IllegalArgumentException("El folio no puede estar vacío.");
        if (cliente == null || cliente.isEmpty()) throw new IllegalArgumentException("El cliente no puede estar vacío.");
        if (litrosAceite < 1 || litrosAceite > 8) throw new IllegalArgumentException("Litros de aceite fuera de rango (1 a 8).");
        
        this.folio = folio;
        this.cliente = cliente;
        this.litrosAceite = litrosAceite;
        // Regla del problema: $1,000 de mano de obra más $90 por cada litro de aceite
        this.cobro = 1000.0 + (90.0 * litrosAceite);
    }

    // Métodos obligatorios de la interfaz Venta
    public String getFolio() { return folio; }
    public String getCliente() { return cliente; }
    public String getTipoNombre() { return "Afinación"; }
    public double getCobro() { return cobro; }

    // Regla de cancelación: exige 2 horas o más y devuelve el 90%
    public double cancelar(int horasFaltantes) throws CancelacionFueraDePlazoException {
        int horasRequeridas = 2;
        if (horasFaltantes < horasRequeridas) {
            throw new CancelacionFueraDePlazoException("Cancelación rechazada. Se requerían " + horasRequeridas + " horas y había " + horasFaltantes );
        }
        return this.cobro * 0.90; 
    }
}

// Clase Frenos: cumple con Venta y Cancelable
class Frenos implements Venta, Cancelable {
    private String folio;
    private String cliente;
    private int ejes;
    private double cobro;

    // Constructor: aquí validamos que los datos sean correctos antes de crear el objeto. 
    // Si algo está mal, lanzamos un error para que no entre al sistema.
    public Frenos(String folio, String cliente, int ejes) throws IllegalArgumentException {
        if (folio == null || folio.isEmpty()) throw new IllegalArgumentException("El folio no puede estar vacío.");
        if (cliente == null || cliente.isEmpty()) throw new IllegalArgumentException("El cliente no puede estar vacío.");
        if (ejes < 1 || ejes > 2) throw new IllegalArgumentException("Número de ejes inválido (1 o 2).");

        this.folio = folio;
        this.cliente = cliente;
        this.ejes = ejes;
        
        // Regla del problema: $650 por eje; si se trabajan los 2, se descuentan $100 del total
        double total = 650.0 * ejes;
        if (ejes == 2) {
            total -= 100.0; 
        }
        this.cobro = total;
    }

    // Métodos obligatorios de la interfaz Venta
    public String getFolio() { return folio; }
    public String getCliente() { return cliente; }
    public String getTipoNombre() { return "Frenos"; }
    public double getCobro() { return cobro; }

    // Regla de cancelación: exige 4 horas o más y devuelve el 70%
    public double cancelar(int horasFaltantes) throws CancelacionFueraDePlazoException {
        int horasRequeridas = 4;
        if (horasFaltantes < horasRequeridas) {
            throw new CancelacionFueraDePlazoException("Cancelación rechazada. Se requerían " + horasRequeridas + " horas y había " + horasFaltantes );
        }
        return this.cobro * 0.70; 
    }
}

// Clase Diagnóstico: implementa Venta pero NO implementa Cancelable 
class Diagnostico implements Venta {
    private String folio;
    private String cliente;
    private int horas;
    private boolean clienteFrecuente;
    private double cobro;

    // Constructor: aquí validamos que los datos sean correctos antes de crear el objeto. 
    // Si algo está mal, lanzamos un error para que no entre al sistema.
    public Diagnostico(String folio, String cliente, int horas, boolean clienteFrecuente) throws IllegalArgumentException {
        if (folio == null || folio.isEmpty()) throw new IllegalArgumentException("El folio no puede estar vacío.");
        if (cliente == null || cliente.isEmpty()) throw new IllegalArgumentException("El cliente no puede estar vacío.");
        if (horas < 1 || horas > 6) throw new IllegalArgumentException("Horas de diagnóstico fuera de rango (1 a 6).");

        this.folio = folio;
        this.cliente = cliente;
        this.horas = horas;
        this.clienteFrecuente = clienteFrecuente;

        // Regla del problema: $300 por hora; si es frecuente, la primera hora no se cobra
        int horasCobrables = clienteFrecuente ? Math.max(0, horas - 1) : horas;
        this.cobro = 300.0 * horasCobrables;
    }
    // Métodos obligatorios de la interfaz Venta
    public String getFolio() { return folio; }
    public String getCliente() { return cliente; }
    public String getTipoNombre() { return "Diagnóstico"; }
    public double getCobro() { return cobro; }
}

// Clase Refacción: cumple con Venta y Cancelable
class Refaccion implements Venta, Cancelable {
    private String folio;
    private String cliente;
    private String descripcion;
    private double precioUnitario;
    private int cantidad;
    private double cobro;

    // Constructor: aquí validamos que los datos sean correctos antes de crear el objeto. 
    // Si algo está mal, lanzamos un error para que no entre al sistema.
    public Refaccion(String folio, String cliente, String descripcion, double precioUnitario, int cantidad) throws IllegalArgumentException {
        if (folio == null || folio.isEmpty()) throw new IllegalArgumentException("El folio no puede estar vacío.");
        if (cliente == null || cliente.isEmpty()) throw new IllegalArgumentException("El cliente no puede estar vacío.");
        if (descripcion == null || descripcion.isEmpty()) throw new IllegalArgumentException("La descripción no puede estar vacía.");
        if (precioUnitario <= 0) throw new IllegalArgumentException("El precio unitario debe ser mayor a cero.");
        if (cantidad < 1) throw new IllegalArgumentException("La cantidad debe ser al menos 1.");

        this.folio = folio;
        this.cliente = cliente;
        this.descripcion = descripcion;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;

        // Regla del problema: precio por cantidad; si se llevan 4 piezas o más, 5% de descuento
        double subtotal = precioUnitario * cantidad;
        if (cantidad >= 4) {
            subtotal *= 0.95; 
        }
        this.cobro = subtotal;
    }
    // Métodos obligatorios de la interfaz Venta
    public String getFolio() { return folio; }
    public String getCliente() { return cliente; }
    public String getTipoNombre() { return "Refacción"; }
    public double getCobro() { return cobro; }

    // Regla de cancelación: exige 24 horas o más y devuelve el 100%
    public double cancelar(int horasFaltantes) throws CancelacionFueraDePlazoException {
        int horasRequeridas = 24;
        if (horasFaltantes < horasRequeridas) {
            throw new CancelacionFueraDePlazoException("Cancelación rechazada. Se requerían " + horasRequeridas + " horas y había " + horasFaltantes + ".");
        }
        return this.cobro * 1.00; 
    }
}

// Clase CajaTaller: aquí guardamos la colección y hacemos todas las operaciones
class CajaTaller {
    // Una sola colección (lista) para todas las ventas
    private List<Venta> ventas = new ArrayList<>();

    // Método para registrar validando que no existan folios repetidos
    public void registrarVenta(Venta v) {
        for (Venta existente : ventas) {
            if (existente.getFolio().equalsIgnoreCase(v.getFolio())) {
                System.out.println("Error: El folio " + v.getFolio() + " ya existe en el sistema.");
                return;
            }
        }
        ventas.add(v);
        System.out.println("Registrado con éxito: " + v.getTipoNombre() + " con folio " + v.getFolio());
    }

    // Recorre la lista una vez para imprimir, sumar totales, contar tipos y sacar el mayor cobro
    public void mostrarReportes() {
        System.out.println("\n--- LISTADO DE VENTAS ---");
        double totalDia = 0;
        int cAfinacion = 0, cFrenos = 0, cDiagnostico = 0, cRefaccion = 0;
        Venta mayor = null;

        for (Venta v : ventas) {
            System.out.println("Folio: " + v.getFolio() + " | Tipo: " + v.getTipoNombre() + " | Cliente: " + v.getCliente() + " | Cobro: $" + v.getCobro());
            
            // Sumamos al total del día
            totalDia += v.getCobro();

            // Contamos cuántos hay de cada tipo usando el nombre del tipo
            String tipo = v.getTipoNombre();
            if (tipo.equals("Afinación")) cAfinacion++;
            else if (tipo.equals("Frenos")) cFrenos++;
            else if (tipo.equals("Diagnóstico")) cDiagnostico++;
            else if (tipo.equals("Refacción")) cRefaccion++;

            // Evaluamos cuál tiene el mayor cobro
            if (mayor == null || v.getCobro() > mayor.getCobro()) {
                mayor = v;
            }
        }

        System.out.println("Total del día: $" + totalDia);
        System.out.println("Conteo -> Afinación: " + cAfinacion + ", Frenos: " + cFrenos + ", Diagnóstico: " + cDiagnostico + ", Refacción: " + cRefaccion);
        if (mayor != null) {
            System.out.println("Venta con mayor cobro: Folio " + mayor.getFolio() + " con $" + mayor.getCobro());
        }
        System.out.println("-------------------------\n");
    }

    // Busca una venta por folio para cancelarla
    public void cancelarVenta(String folio, int horasFaltantes) {
        Venta encontrada = null;
        for (Venta v : ventas) {
            if (v.getFolio().equalsIgnoreCase(folio)) {
                encontrada = v;
                break;
            }
        }

        // Si no se encontró el folio
        if (encontrada == null) {
            System.out.println("Aviso: El folio " + folio + " no existe.");
            return;
        }

        // Si el objeto encontrado no implementa la interfaz Cancelable 
        if (!(encontrada instanceof Cancelable)) {
            System.out.println("Aviso: La venta " + folio + " (" + encontrada.getTipoNombre() + ") no es cancelable");
            return;
        }

        // Intentamos cancelar aplicando las reglas de tiempo
        try {
            Cancelable c = (Cancelable) encontrada;
            double reembolso = c.cancelar(horasFaltantes);
            ventas.remove(encontrada); // Se elimina de la lista si procede
            System.out.println("Venta " + folio + " cancelada correctamente. Reembolso: $" + reembolso);
        } catch (CancelacionFueraDePlazoException e) {
            // Si no cumple el plazo, atrapamos el error propio del negocio
            System.out.println("Error de negocio: " + e.getMessage());
        }
    }

    // Simula cuánto se reembolsaría si todo lo cancelable se cancelara hoy con 48 hrs de anticipación
    public void simularReembolsoTotal48Horas() {
        double totalReembolso = 0;
        for (Venta v : ventas) {
            if (v instanceof Cancelable) {
                try {
                    totalReembolso += ((Cancelable) v).cancelar(48);
                } catch (Exception e) {}
            }
        }
        System.out.println("Simulación de reembolso total con 48 hrs: $" + totalReembolso + "\n");
    }
}

// Clase principal que ejecuta todas las pruebas del examen
public class TallerAutoFix {
    public static void main(String[] args) {
        CajaTaller caja = new CajaTaller();

        // 1. Probando rechazo de datos inválidos
        try { new Afinacion("E1", "Pedro", 10); } catch (Exception e) { System.out.println("Rechazado correctamente: " + e.getMessage()); }
        try { new Frenos("E2", "Lucía", 3); } catch (Exception e) { System.out.println("Rechazado correctamente: " + e.getMessage()); }

        // 2. Registrando las 8 ventas válidas (2 de cada tipo)
        caja.registrarVenta(new Afinacion("A01", "Juan", 4));
        caja.registrarVenta(new Afinacion("A02", "María", 2));
        caja.registrarVenta(new Frenos("F01", "Roberto", 1));
        caja.registrarVenta(new Frenos("F02", "Ana", 2));
        caja.registrarVenta(new Diagnostico("D01", "Luis", 3, true));
        caja.registrarVenta(new Diagnostico("D02", "Carla", 2, false));
        caja.registrarVenta(new Refaccion("R01", "Mario", "Pastillas", 250.0, 2));
        caja.registrarVenta(new Refaccion("R02", "Diana", "Aceite", 150.0, 5));

        // 3. Probando el rechazo por folio repetido
        try {
            caja.registrarVenta(new Afinacion("A01", "Repetido", 3));
        } catch (Exception e) {}

        // 4. Mostramos el reporte inicial
        caja.mostrarReportes();

        // 5. Simulación a 48 horas sin modificar la lista
        caja.simularReembolsoTotal48Horas();

        // 6. Probando las 4 cancelaciones 
        caja.cancelarVenta("D01", 10); // Cancelar un tipo NO cancelable (Diagnóstico)
        caja.cancelarVenta("X99", 10); // Cancelar un folio INEXISTENTE
        caja.cancelarVenta("A01", 1);  // Cancelar FUERA DE PLAZO (pide 2 hrs y le damos 1)
        caja.cancelarVenta("A01", 5);  // Cancelación ACEPTADA con éxito

        // 7. Reporte final después de la cancelación
        caja.mostrarReportes();
    }
}