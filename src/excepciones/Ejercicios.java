package excepciones;

import java.util.ArrayList;

class Socio{
    private String nombre;
    private int edad;

    public Socio(String nombre, int edad){
        if(nombre == null || nombre.isBlank()){
            throw new IllegalArgumentException("El nombre no puede estar vacio");
        }
        if(edad<15){
            throw new IllegalArgumentException("La edad minima es de 15 años (recibida: " + edad + " )");
        }
        this.nombre = nombre;
        this.edad = edad;
    }
    public String getNombre(){return nombre; }
}
public class Ejercicios {
    static void metodo(int[] datos, int i){ 
        try{
            System.out.println("A");
            int r = 100/datos[i];
            System.out.println("B" + r);
        }catch(ArithmeticException error){
            System.out.println("C");
        }catch(ArrayIndexOutOfBoundsException error){
            System.out.println("D");
        }finally{
            System.out.println("E");
        }
        System.out.println("F");
    }
    public static void main(String[] args) {
        //Ejercicio 1. ¿Que imprime?
        int [] datos = {5,0};
        metodo(datos, 0); //A, B 20, E , F
        metodo(datos, 1); //A, C , E, F
        metodo(datos, 2); //A, D, E, F

        // Ejercicio 2 , sumar solo lo valido
        String [] textos = {"12", "abc", "7", "", "3.5", "-4"};
        int contador = 0, suma = 0;
        for (int i = 0; i <= textos.length-1; i++) {
            try {
                suma += Integer.parseInt(textos[i]);

            } catch (NumberFormatException error) {
                contador++;
              
            }
            
        }
        System.out.println("Suma de enteros validos: " + suma);
        System.out.println("Datos invalidos: " + contador);

        //Ejercicio 3. Validar con throw

        String [] nombres = {"Ana", "", "Luis", "Marta", "   "};
        int [] edades = {10,30,14,22,18};

        ArrayList<Socio> socios = new ArrayList<>();
        for (int i = 0; i < nombres.length; i++){
            try {
                socios.add(new Socio(nombres[i], edades[i]));
                
            } catch (IllegalArgumentException error) {
                System.out.println("Rechazado: " + error.getMessage());
                
            }
        }
        System.out.println("Socios registrados: " + socios.size());
    }
}
