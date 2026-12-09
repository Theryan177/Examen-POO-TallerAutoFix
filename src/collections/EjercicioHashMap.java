package collections;

import java.util.HashMap;
import java.util.Map;

public class EjercicioHashMap {
    public static void main(String[] args) {
        //Crear un HashMap (código -> nombre del perfume)
        Map<String, String> inventario = new HashMap<>();

        //Registrar al menos 5 perfumes
        inventario.put("P01", "Dior");
        inventario.put("P02", "Versace");
        inventario.put("P03", "Hawas");
        inventario.put("P04", "Azzaro");
        inventario.put("P05", "Boss");

        //Mostrar todos los perfumes registrados
        System.out.println("Perfumes registrados: " + inventario);

        //Buscar un perfume mediante su código
        System.out.println("Perfume con código P03: " + inventario.get("P03"));

        //Modificar el nombre de uno de los perfumes
        inventario.put("P02", "Versace Eros");

        //Eliminar un perfume del inventario
        inventario.remove("P04");

        //Mostrar cuántos perfumes quedan registrados al finalizar
        System.out.println("Inventario final: " + inventario);
        System.out.println("Total de perfumes restantes: " + inventario.size());
    }
}
