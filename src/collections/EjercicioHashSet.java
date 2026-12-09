package collections;
import java.util.HashSet;
import java.util.Set;

public class EjercicioHashSet {
    public static void main(String[] args) {
        //Instancia de HashSet
        Set<String> etiquetas = new HashSet<>();

        etiquetas.add("playa");
        etiquetas.add("sol");
        etiquetas.add("playa"); // Duplicado, se ignora
        etiquetas.add("verano");
        etiquetas.add("sol");   // Duplicado, se ignora

        System.out.println("Etiquetas únicas: " + etiquetas);
        System.out.println("¿Incluye 'verano'? " + etiquetas.contains("verano"));
    }
}
