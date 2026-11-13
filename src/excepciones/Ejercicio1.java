package excepciones;

import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Throwable e = new Throwable();

        try{
            double div = 10/0;
        }catch(ArithmeticException error){
            System.out.println("no se puede dividir entre 0 " + e.getMessage());
        }
        System.out.println("sigue");

        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa un num");
        int op = sc.nextInt();

        String nombre = null;
        nombre.length();
        System.out.println(Integer.parseInt("abc"));

        int[] numeros = {10,20,30};
        System.out.println("Inicio");
        System.out.println(numeros[5]);
        System.out.println("fin");

    }
}
