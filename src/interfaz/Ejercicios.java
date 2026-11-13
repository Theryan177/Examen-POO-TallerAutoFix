package interfaz;

import java.util.ArrayList;

interface Mostrable {
    void mostrar();
}

//Class para libro y implementacion de Mostrable
class Libro implements Mostrable {
    private String titulo;
    private String autor;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    @Override
    public void mostrar() {
        System.out.println("====Datos del libro====");
        System.out.println("Libro: " + titulo);
        System.out.println("Autor: " + autor);
    }
}

//Class para pelicula y implementacion de Mostrable
class Pelicula implements Mostrable {
    private String titulo;
    private int minutos;

    public Pelicula(String titulo, int minutos) {
        this.titulo = titulo;
        this.minutos = minutos;
    }

    @Override
    public void mostrar() {
        System.out.println("====Datos de la pelicula====");
        System.out.println("Película: " + titulo );
        System.out.println("Duracion: " + minutos + " min");
    }
}
public class Ejercicios {
    public static void main(String[] args) {
        //Crear el ArrayList de tipo Mostrable
        ArrayList<Mostrable> lista = new ArrayList<>();

        //guardar un libro y una película en el array
        lista.add(new Libro("Pinocho", "Guillermo del Toro"));
        lista.add(new Pelicula("El Señor de los Anillos", 201));

        //Mostrar la informacion con el metodo, al recorrer el arreglo con for ech
        for (Mostrable item : lista) {
            item.mostrar();
        }
    }

}
