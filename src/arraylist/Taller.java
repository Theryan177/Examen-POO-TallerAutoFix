package arraylist;

import java.util.ArrayList;


class Alumno {
    private String nombre;
    private int edad;
    private boolean pagoCompleto;

    public Alumno(String nombre, int edad, boolean pagoCompleto) {
        this.nombre = nombre;
        this.edad = edad;
        this.pagoCompleto = pagoCompleto;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public boolean getPagoCompleto() { return pagoCompleto; }
    public void setPagoCompleto(boolean pagoCompleto) { this.pagoCompleto = pagoCompleto; }
    public void setEdad(int edad) { this.edad = edad; }



    @Override
    public String toString() {
        return nombre + " (" + edad + " años, pago: " + (pagoCompleto ? "completo" : "pendiente") + ")";
    }
}
public class Taller {
    public static void main(String[] args) {
        // Límite de capacidad del taller
        final int CAPACIDAD_MAX = 20;

        //Parte 1
        // Creacion de una lista vacia, del tipo alumno
        System.out.println("=== Crear lista vacia ===");
        ArrayList<Alumno> inscritos = new ArrayList<>();
        System.out.println("\nLista recien creada: " + inscritos);
        System.out.println("\n¿Esta vacia? " + inscritos.isEmpty());

        // Agregar datos
        inscritos.add(new Alumno("Ana", 11, true));
        inscritos.add(new Alumno("Luis", 10, false));
        inscritos.add(new Alumno("Marco", 7,true));
        inscritos.add(new Alumno("Sofia", 5,true));
        inscritos.add(new Alumno("Juan", 15,false));
        inscritos.add(new Alumno("Chucho", 20,false));
        inscritos.add(new Alumno("Hugo", 25,true));
        inscritos.add(new Alumno("Angel", 19,true));

        System.out.println("\nLista tras agregar alumnos: " + inscritos);
        System.out.println("\nNumero total de inscritos: " + inscritos.size());

        //Parte 2
        //Buscar alumno por nombre y actualizar su pago
        System.out.println("\nActualizar pago de un alumno:");
        String nombreBuscado = "Luis";
        for (int i = 0; i<inscritos.size();i++){
            if (inscritos.get(i).getNombre().equals(nombreBuscado)) {
                inscritos.get(i).setPagoCompleto(true);
                System.out.println("Se actualizó el pago de " + nombreBuscado + " a completo.");
                break;
            }
        }

        //Agregar un alumno en la posicion 0
        System.out.println("\nAgregar alumno en posición 0 (Lista de espera prioritaria):");
        inscritos.add(0, new Alumno("Carlos", 12, true));
        System.out.println("Se agregó a Carlos en la primera posición.");

        //Reemplazar datos de un alumno para corregir su edad
        System.out.println("\n=== Corrección de edad ===");
        //Corregimos la edad de LUis
        inscritos.set(2, new Alumno("Luis", 12, true));
        System.out.println("Se corrigió la edad de Luis a 12 años.");

        System.out.println("\nLista despues de los 3 cambios : " + inscritos);


        //Parte 3

        int pagoPendiente = 0;
        double sumaEdad = 0;
        Alumno alumnoMayor = inscritos.get(0);
        //mostrado del grupo infantil
        System.out.println("\n=== Alumnos del Grupo Infantil ===");
        for(Alumno alum : inscritos){
            if (alum.getEdad() < 12){
                System.out.println(alum.getNombre() + " (" + alum.getEdad() + " años)");
            }
            //Contador de pago pendiente
            if (!alum.getPagoCompleto()) {
                pagoPendiente++;
            }
            //Alumno de mayor edad
            if (alum.getEdad() > alumnoMayor.getEdad()) {
                alumnoMayor = alum;
            }
            //Suma de edades
            sumaEdad += alum.getEdad();
        }

        //Pormedio de la edad 
        double edadPromedio = sumaEdad / inscritos.size();

        System.out.println("\nAlumnos con pago pendiente: " + pagoPendiente);
        System.out.printf("Edad promedio del grupo: %.2f años%n", edadPromedio);
        System.out.println("Alumno de mayor edad: " + alumnoMayor.getNombre() + " con " + alumnoMayor.getEdad() + " años");


        //Parte 4
        //Eliminacion de alumnos pendientes y lugares restantes
        for (int i = inscritos.size() - 1; i >= 0; i--) {
            if (!inscritos.get(i).getPagoCompleto()) {
                inscritos.remove(i);
            }
        }

        int lugaresDisponibles = CAPACIDAD_MAX - inscritos.size();
        System.out.println("\nTotal Inscritos : " + inscritos.size());
        System.out.println("Lista despues de la eliminacion: " + inscritos);
        System.out.println("\nLugares disponibles: " + lugaresDisponibles);

        //Modificar el de la miss por escaner con menu y tener un metodo para que la lista sea en vertical y otro metodo que sustituya lo de el indexOf lo de buscar al alumno que le voy a modificar el pago
    }
}