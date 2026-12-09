package collections;

import java.util.TreeMap;

public class EjercicioTreeMap {
    public static void main(String[] args) {
        //Crear TreeMap<String, Integer> e insertar 5 frutas en desorden (incluyendo un valor null)
        TreeMap<String, Integer> frutas = new TreeMap<>();
        frutas.put("Pera", 18);
        frutas.put("Manzana", 22);
        frutas.put("Uva", null);
        frutas.put("Fresa", 30);
        frutas.put("Banana", 15);

        //Imprimir el mapa para ver el orden automático por clave
        System.out.println("Mapa ordenado: " + frutas);

        //Actualizar el valor de una fruta y eliminar la que tiene valor null
        frutas.put("Manzana", 25);
        frutas.remove("Uva");
        System.out.println("Después de actualizar Manzana y eliminar Uva: " + frutas);

        //Imprimir primera clave, última clave y rango de "Fresa" a "Pera"
        System.out.println("Primera clave: " + frutas.firstKey());
        System.out.println("Última clave: " + frutas.lastKey());
        System.out.println("Rango de 'Fresa' a 'Pera': " + frutas.subMap("Fresa", "Pera"));

        //Imprimir la clave anterior y la siguiente a "Kiwi"
        System.out.println("Clave anterior a 'Kiwi': " + frutas.lowerKey("Kiwi"));
        System.out.println("Clave siguiente a 'Kiwi': " + frutas.higherKey("Kiwi"));
    }
}
