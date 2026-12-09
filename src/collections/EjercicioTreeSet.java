package collections;

import java.util.TreeSet;

public class EjercicioTreeSet {
    public static void main(String[] args) {
        //Crear un TreeSet de tipo Integer
        TreeSet<Integer> calificaciones = new TreeSet<>();

        //Agregar todas las calificaciones
        calificaciones.add(90);
        calificaciones.add(75);
        calificaciones.add(85);
        calificaciones.add(90);
        calificaciones.add(100);
        calificaciones.add(75);
        calificaciones.add(95);

        //Mostrar las calificaciones ordenadas (sin duplicados, de menor a mayor)
        System.out.println("Calificaciones ordenadas: " + calificaciones);

        //Eliminar la calificación 85
        calificaciones.remove(85);

        //Mostrar el resultado final
        System.out.println("Resultado final sin el 85: " + calificaciones);
    }
}
