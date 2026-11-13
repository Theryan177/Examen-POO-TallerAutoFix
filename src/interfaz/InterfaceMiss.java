package interfaz;

import java.util.ArrayList;

interface Cobrable {
    double calcularCobro();
    String descripcion();
    
}

interface Imprimible{
    void imprimir();
}

abstract class Vehiculo implements Cobrable {
    private String placa;
    private int horas;
    public Vehiculo(String placa, int horas) { 
        this.placa = placa; this.horas = horas; 
    }
    public String getPlaca() { 
        return placa; 
    }
    public int getHoras() { 
        return horas; 
    }
    public abstract String getTipo();
    @Override
    public String descripcion() { 
        return getTipo() + " " + placa; 
    }
}

class Moto extends Vehiculo {
    public Moto(String placa, int horas) { 
        super(placa, horas); 
    }
    @Override 
    public String getTipo() { 
        return "Moto"; 
    }
    @Override 
    public double calcularCobro(){
        return Math.min((getHoras()*10), 60);
    }
}

class Auto extends Vehiculo implements Imprimible {
    public Auto(String placa, int horas) { 
        super(placa, horas); 
    }
    @Override 
    public String getTipo() { 
        return "Auto,"; 
    }
    @Override 
    public double calcularCobro(){
        return Math.min((getHoras()*20), 150);
    }
    @Override // tiquet Descripcion y horas que lleva
    public void imprimir(){
        System.out.println("===Ticket===");
        System.out.println("Descripcion: "+ descripcion());
        System.out.println("Horas que lleva: "+ getHoras());
    }

}

class Socio implements Cobrable, Imprimible{
    private String nombre;
    private int meses;
    public Socio(String nombre, int meses) { 
        this.nombre = nombre; this.meses = meses; 
    }
    public String descripcion() { 
        return "Socio " + nombre; 
    }
    @Override 
    public double calcularCobro(){
        return 600 * meses;
    }
    @Override //recibo, el nombre y los meses que lleva
    public void imprimir(){
        System.out.println("===Recibo===");
        System.out.println("Nombre: "+nombre);
        System.out.println("Meses que lleva: "+ meses);
    }
}

class Consulta implements Cobrable{
    private String mascota;
    public Consulta(String mascota) { 
        this.mascota = mascota; 
    }
    public String descripcion() { 
        return "Consulta de " + mascota; 
    }
    @Override 
    public double calcularCobro(){
        return 350;
    }
}

public class InterfaceMiss{
    public static void main(String[] args) {
        ArrayList<Cobrable> cobros = new ArrayList<>();
        cobros.add(new Moto("Mot-1", 3));
        cobros.add(new Auto("Aut-1", 3));
        cobros.add(new Socio("Ana", 3));
        cobros.add(new Consulta(" Firulais"));

        //Nuevo array list de imprimible por lo menos 4 objetos
        ArrayList<Imprimible> imprimibles = new ArrayList<>();
        imprimibles.add(new Auto("Aut-1", 4));
        imprimibles.add(new Socio("Ana", 2));
        imprimibles.add(new Auto("Aut-2", 5));
        imprimibles.add(new Socio("Carlos", 6));

        System.out.println("===Lista de cobros===");
        for(Cobrable c : cobros){
            System.out.println(c.descripcion() + "-> $" + c.calcularCobro());
        }

        System.out.println("\n===Lista de Tickets y Recibos===");
        for(Imprimible i : imprimibles){
            i.imprimir();
        }
    }
}