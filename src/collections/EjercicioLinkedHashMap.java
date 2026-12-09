package collections;

import java.util.LinkedHashMap;
import java.util.Map;

public class EjercicioLinkedHashMap {
    public static void main(String[] args) {
        Map<Integer, String> pestanas = new LinkedHashMap<>();

        //Abrir tres pestañas
        pestanas.put(1, "Inicio");
        pestanas.put(2, "Noticias");
        pestanas.put(3, "Correo");

        //Prediccion
        //Al actualizar la pestaña 1 a "Panel Principal", conserva su posición inicial (primero).
        //Al eliminar la pestaña 2, desaparece del mapa y quedan 1 y 3 en ese orden.

        //Cambiar título de la pestaña 1
        pestanas.put(1, "Panel Principal");

        //Cerrar la pestaña 2
        pestanas.remove(2);

        //Imprimir pestañas restantes
        System.out.println("Pestañas abiertas:");
        for (Map.Entry<Integer, String> entrada : pestanas.entrySet()) {
            System.out.println("Pestaña " + entrada.getKey() + ": " + entrada.getValue());
        }
    }
}
