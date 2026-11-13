/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foreach;

import java.util.Arrays;

/**
 *
 * @author garci
 */
class Palabras{
    
    private String palabra;

    public Palabras(String palabra) {
        this.palabra = palabra;
    }

    public String getPalabra() {
        return palabra;
    }
}

class Alumnos{
    private String nombre;
    private double promedio;

    public Alumnos(String nombre, double promedio) {
        this.nombre = nombre;
        this.promedio = promedio;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPromedio() {
        return promedio;
    }
}
public class Desafios {
    public static void main(String[] args) {
        
        //este problema cuenta las letras que tienen toas las palabras
        // en el arreglo una por una la que tenga mas de 5 se suma 1 al contador
        System.out.println("\nDESAFIO 1: Contar Palabras");
        int contador = 0;
        String[] palabras = {"Sol","Computadora","mesa","algoritmo","luz"};
        
        for(String palab : palabras){
            if (palab.length() > 5){
                contador += 1;
            }
        } 
        System.out.println("\nDe estas palabras:(sol, computadora, mesa, algoritmo, luz)");
        System.out.println(contador + " Tienen mas de 5 letras");
        
        
        /*En este problema simplemente recorres el arreglo y vas imprimiendo
        la posicion en la que esta +1 para que te de de el 1 al 5*/
        System.out.println("\nDESAFIO 2: Mostrar Alumnos");
        
        Alumnos[] grupo = {
            new Alumnos("Ana", 9.8),
            new Alumnos("Jose", 8.7),
            new Alumnos("Juan", 7.0),
            new Alumnos("Elias", 10.0),
            new Alumnos("Elizabeth", 6.8),
        };
        
        for (int i = 0; i < grupo.length; i++) {
            System.out.println("Alumno " + (i+1) +" de 5");
        }
        
        /* Este problema inicia tomando que el primer alumno es el de mayor promedio
        y se va comparando con cada uno de los demas el que sea mayor ahora se cambiara
        como el de mejor promedio y asi susesivamente asta compatrarlos todos
        y al final imprimir el de mayor promedio*/
        System.out.println("\nDESAFIO 3: Mostrar Promedio Mas Alto");
        
        Alumnos mejorProm = grupo[0];
        
        for (Alumnos alumno : grupo) {
            if (alumno.getPromedio() > mejorProm.getPromedio()) {
            mejorProm = alumno;
            }
        }
        System.out.println("El alumno con el mejor promedio es: " + mejorProm.getNombre()+ " con " + mejorProm.getPromedio());
        
        
        
        
        
        //Este codigo intenta duplicar cada precio de un arreglo,
        //pero no funciona. Explica porque y corrigelo
        double[] precios = {100.0, 250.0, 80.0};
        
        for (int i = 0; i < precios.length; i++) {
            precios[i] = precios[i] * 2;
        }
        System.out.println(Arrays.toString(precios));
        //Se espera que precios ahora sea {200.0, 500.0, 160.0}
        //El programa no funcionaba porque el foreach solo cambia el valor en una copia de el dato de el arreglo
        //Mientras que el arreglo se mantiene igual sin cambios, al usar for normal estos valores ya cambian.
    }
}
