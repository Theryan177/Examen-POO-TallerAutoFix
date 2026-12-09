package collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class EjercicioListSorting {
    public static void main(String[] args) {
        List<Integer> numeros = new ArrayList<>();
        numeros.add(12);
        numeros.add(4);
        numeros.add(9);
        numeros.add(2);
        numeros.add(15);
        numeros.add(6);

        Collections.sort(numeros);

        System.out.println("Lista ordenada de menor a mayor: " + numeros);
    }
}
