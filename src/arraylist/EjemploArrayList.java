/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package arraylist;

import foreach.Alumnos;
import java.util.ArrayList;

/**
 *
 * @author garci
 */
public class EjemploArrayList {
    public static void main(String[] args) {
        //Creacion de una lista vacia,  del tipo alumno
        System.out.println("=== Crear lista vacia ===");
        ArrayList<Alumnos> grupo = new ArrayList<>();
        System.out.println("Lista recien creada: " + grupo);
        System.out.println("¿Esta vacia? " + grupo.isEmpty());
        //Agregar datos
        System.out.println("\n === Agregar alumnos con add(elemento) === ");
        grupo.add(new Alumnos("Ana", 8.7));
        grupo.add(new Alumnos("Luis", 5.2));
        grupo.add(new Alumnos("Marco", 7.7));
        grupo.add(new Alumnos("Sofia", 9.7));
        grupo.add(new Alumnos("Juan", 4.7));
        System.out.println("Lista tras agregar alumnos: " + grupo);
        System.out.println("Tamaño actual: " + grupo.size());
        //Insercion por posicion
        System.out.println("\n === Agregar alumnos con add(Indice, elemento) === ");
        grupo.add(2, new Alumnos("Diego", 6.5));
        System.out.println("Lista actualizada: " + grupo);
        //Acceder y modificar
        System.out.println("\n === Leer con get() y modificar con set() === ");
        Alumnos primero = grupo.get(0);
        System.out.println("Primero en la lista: " + primero);
        grupo.set(1, new Alumnos("Luis", 7.8));
        System.out.println("Lista con calificacion de Luis corregida " + grupo);
        
        //Recorrer con foreach (solo lectura)
        System.out.println("\n === Recorrer con for-each ===");
        for(Alumnos alum : grupo){
            System.out.println(" " + alum);
        }
        //Recorrer el arreglo para procesar y modificar
        System.out.println("\n === Aplicar 0.5 pts a quien tenga menos de 7.0 ===");
        for (int i = 0; i < grupo.size(); i++) {
            Alumnos alum = grupo.get(i); 
            if (alum.getPromedio()< 7.0) {
                alum.setPromedio(alum.getPromedio()+0.5);
            }
        }
        System.out.println("Lista despues del ajuste" + grupo);
        //Eliminar
        System.out.println("\n ===Eliminar con remove(indice) y remove(objeto) ===");
        grupo.remove(0);
        System.out.println("Tras eliminacion: "+ grupo);
        System.out.println(primero);
        grupo.remove(primero);
        System.out.println("Tras eliminacion: "+ grupo);
        //Promedio final
        System.out.println("Promedio general y aprobados");
        double suma = 0;
        int aprobados = 0;
        for(Alumnos alum : grupo){
            suma += alum.getPromedio();
            if(alum.getPromedio()>=7.0){
                aprobados++;
            }
        }
        double promedioGrupo = grupo.isEmpty() ? 0: suma/grupo.size();
        /*if(grupo.isEmpty()){
            promedioGrupo = 0;
        }else{
            promedioGrupo = suma / grupo.size();
        }*/
        System.out.printf("Promedio general: %.2f%n", promedioGrupo);
        System.out.println("Alumnos aprobados: " + aprobados + " de " + grupo.size());
        
        //Vaciar la lista
        System.out.println("\n === Vaciar la lista con clear() ===");
        grupo.clear();
        System.out.println("Lista final" + grupo);
        System.out.println("¿Esta vacia? " + grupo.isEmpty());
    
        ArrayList<String> nombres = new ArrayList<>();
        nombres.add("Ana");
        nombres.add("Luis");
        nombres.add("Juan");
        nombres.add("Marco");
        nombres.add("Sofia");
        nombres.add("Juan");
        
        System.out.println("Lista de nombres: " + nombres);
        //Buscar
        System.out.println("\n === Buscar con contains() y indexOf() === ");
        System.out.println("Contains() comparan el mismo objeto, no el nombre: ");//Es sensible a mayusculas y minusculas
        System.out.println("contains(\"Marco\") "+ nombres.contains("Marco"));
        System.out.println("contains(\"Pablo\") "+ nombres.contains("Pablo"));
        
        System.out.println("indexOf: Devuelve la posicion y si no existe da -1");
        System.out.println("indexOf(\"Marco\") "+ nombres.indexOf("Marco"));
        System.out.println("indexOf(\"Pablo\") "+ nombres.indexOf("Pablo"));
        
        System.out.println("Elementos repetidos con indexOf");
        System.out.println("indexOf(\"Juan\") "+ nombres.indexOf("Juan"));
        System.out.println("lastIndexOf(\"Juan\") "+ nombres.lastIndexOf("Juan"));
        
        int posicionAlum = -1;
        for (int i = 0; i < grupo.size(); i++) {
            if (grupo.get(i).getNombre().equals("Marco")) {
                posicionAlum = i;
                break;
            }
        }
        System.out.println("Marco esta en la posicion: " + posicionAlum);

    }
}
