package interfaz;

import java.util.ArrayList;

interface Tarifable {
    double calcularTarifa();
    String nombre();
}

//Clase 1 taxi
class Taxi implements Tarifable {
    private double kilometros;

    public Taxi(double kilometros) {
        this.kilometros = kilometros;
    }

    @Override
    public double calcularTarifa() {
        return 35 + (12 * kilometros); // $35 precio más $12 por kilómetro
    }

    @Override
    public String nombre() {
        return "Taxi (" + kilometros + " km)";
    }
}

//Clase 2 Hotel
class Hotel implements Tarifable {
    private int noches;

    public Hotel(int noches) {
        this.noches = noches;
    }

    @Override
    public double calcularTarifa() {
        double subtotal = 800 * noches;
        if (noches >= 5) {
            return subtotal * 0.90; // 10% de descuento si son 5 noches o más
        }
        return subtotal;
    }

    @Override
    public String nombre() {
        return "Hotel (" + noches + " noches)";
    }
}

//Clase 3 Cine
class Cine implements Tarifable {
    private int boletos;

    public Cine(int boletos) {
        this.boletos = boletos;
    }

    @Override
    public double calcularTarifa() {
        return 70 * boletos; // $70 por boleto
    }

    @Override
    public String nombre() {
        return "Cine (" + boletos + " boletos)";
    }
}
public class Tarifas {

    public static void main(String[] args) {
        // Guardar los elementos en un Arrat
        ArrayList<Tarifable> listaTarifas = new ArrayList<>();
        listaTarifas.add(new Taxi(10));   // Taxi de 10 km
        listaTarifas.add(new Hotel(5));   // Hotel de 5 noches
        listaTarifas.add(new Cine(4));    // Cine de 4 boletos

        double total = 0;
        Tarifable servicioMasCaro = null;
        double maxTarifa = -1;

        System.out.println("=== Lista de Tarifas ===");
        for (Tarifable t : listaTarifas) {
            double tarifaActual = t.calcularTarifa();
            total += tarifaActual;
            
            System.out.println(t.nombre() + " -> $" + tarifaActual);

            // Lógica para encontrar el servicio más caro
            if (tarifaActual > maxTarifa) {
                maxTarifa = tarifaActual;
                servicioMasCaro = t;
            }
        }

        System.out.println("\nTotal general: $" + total);
        
        if (servicioMasCaro != null) {
            System.out.println("Servicio más caro: " + servicioMasCaro.nombre() + " con $" + maxTarifa);
        }
    }
}
