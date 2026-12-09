package collections;

import java.util.LinkedHashSet;
import java.util.Set;

public class EjercicioLinkedHashSet {
    public static void main(String[] args) {
        //Agregar las páginas 
        Set<String> paginas = new LinkedHashSet<>();
        paginas.add("Google");
        paginas.add("YouTube");
        paginas.add("Facebook");
        paginas.add("Google"); // Repetida, no se duplica
        paginas.add("Instagram");

        //Mostrar las páginas en el orden en que fueron agregadas
        System.out.println("Páginas en orden de visita:");
        for (String pagina : paginas) {
            System.out.println("- " + pagina);
        }

        //Mostrar cuántas páginas diferentes existen
        System.out.println("Total de páginas diferentes: " + paginas.size());

        //Comprobar si se visitó YouTube
        System.out.println("¿Se visitó YouTube? " + paginas.contains("YouTube"));
    }
}
