package excepciones;

import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.Scanner;

public class AprendamosExcepciones {

    public static void main(String[] args) {
        //Arithmetic Excepcion
        try {
            System.out.println("Resultado: " + 10 / 0);
        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir entre cero: " + e.getMessage());
        }
        System.out.println("El código sigue");
        //ArrayIndexOutOfBoundsException
        int numeros[] = {3, 4, 5};
        try {
            System.out.println(numeros[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("No existe el indice en el arreglo: " + e.getMessage());
        }
        //IndexOutOfBoundsException
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(2);
        numbers.add(3);
        numbers.add(4);
        try {
            System.out.println(numeros[5]);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("No existe el indice en el arreglo: " + e.getMessage());
        }
        //NullPointerException
        String name = null;
        try {
            System.out.println(name.length());
        } catch (NullPointerException e) {
            System.out.println("La variable es nula, no tiene longitud: " + e.getMessage());
        }
        //NumberFormatException
        String variable = "abc";
        try {
            System.out.println(Integer.parseInt(variable));
        } catch (NumberFormatException e) {
            System.out.println("No se puede convertir una caracteres a numeros: " + e.getMessage());
        }
        //InputMismatchException
        Scanner sc = new Scanner(System.in);
        try {
            System.out.println("Ingresa un numero: ");
            int num = sc.nextInt();
            System.out.println("Ingresaste: " + num);
        } catch (InputMismatchException e) {
            System.out.println("No ingresaste un numero: " + e.getMessage());
        }
        sc.close();
        

    }
}