package collections;

import java.util.ArrayList;
import java.util.List;

public class EjercicioListArrayList {
    public static void main(String[] args) {
        //Crear List<String> con ArrayList
        List<String> compras = new ArrayList<>();

        //Agregar 5 productos con add()
        compras.add("Leche");
        compras.add("Pan");
        compras.add("Huevos");
        compras.add("Arroz");
        compras.add("Manzanas");

        //Eliminar uno con remove()
        compras.remove("Pan");

        //Modificar dos con set()
        compras.set(0, "Leche deslactosada");
        compras.set(2, "Arroz integral");

        //Imprimir la lista y su tamaño con size()
        System.out.println("Lista de compras: " + compras);
        System.out.println("Tamaño de la lista: " + compras.size());
    }
}
