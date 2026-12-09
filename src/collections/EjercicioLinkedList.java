package collections;

import java.util.LinkedList;

public class EjercicioLinkedList {
    public static void main(String[] args) {
        LinkedList<String> turnos = new LinkedList<>();
        turnos.add("Ana");
        turnos.add("Luis");
        turnos.add("Marta");

        //Añadir a "Carlos" al final
        turnos.addLast("Carlos");

        //Añadir a "Sofía" al principio (turno prioritario)
        turnos.addFirst("Sofía");

        //Mostrar quién es la primera persona
        System.out.println("Primera persona en la fila: " + turnos.getFirst());

        //Atender y eliminar a la primera persona
        String atendida = turnos.removeFirst();
        System.out.println("Persona atendida: " + atendida);

        //Mostrar la fila resultante
        System.out.println("Fila resultante: " + turnos);
    }
}
