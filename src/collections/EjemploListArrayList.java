package collections;

import java.util.ArrayList;
import java.util.List;

public class EjemploListArrayList {
    public static void main(String[] args) {
        // Uso de la interfaz List y instanciación con ArrayList 
        List<String> tareas = new ArrayList<>();

        // add(elemento) - Agrega al final de la lista
        tareas.add("Estudiar POO");
        tareas.add("Hacer práctica en VS Code");
        tareas.add("Subir repo a GitHub");

        //add(indice, elemento) - Agrega en una posición específica y lo demas se recorre 
        tareas.add(1, "Repasar interfaz List");

        //get(indice) - Obtiene el elemento en la posición indicada (empieza en 0)
        System.out.println("Primera tarea: " + tareas.get(0));

        //set(indice, nuevoValor) - Reemplaza o modifica un elemento existente en la posicion especificada
        tareas.set(2, "Terminar presentación de Collections");

        //size() - Devuelve cuántos elementos tiene la lista
        System.out.println("Cantidad de tareas: " + tareas.size());

        //contains(elemento) - Verifica si existe un elemento (devuelve true o false)
        System.out.println("¿Incluye 'Subir repo a GitHub'? " + tareas.contains("Subir repo a GitHub"));

        //indexOf(elemento) - Devuelve el índice de la primera coincidencia (-1 si no está)
        System.out.println("Índice de 'Subir repo a GitHub': " + tareas.indexOf("Subir repo a GitHub"));

        //isEmpty() - Revisa si la lista está vacía (true o false)
        System.out.println("¿La lista está vacía? " + tareas.isEmpty());

        //remove(indice) y remove(objeto) - Elimina por posición o por valor
        tareas.remove(0); // Elimina "Estudiar POO"
        tareas.remove("Repasar interfaz List"); // Elimina ese texto exacto

        //Recorrer la lista con for-each
        System.out.println("\n--- Tareas restantes ---");
        for (String tarea : tareas) {
            System.out.println(tarea);
        }

        //clear() - Borra todos los elementos de la lista
        tareas.clear();
        System.out.println("\nDespués de clear(), ¿está vacía? " + tareas.isEmpty());
    }
}

