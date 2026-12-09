package collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;

class Libro {
    private String codigo;
    private String titulo;
    private String genero;
    private int anio;

    public Libro(String codigo, String titulo, String genero, int anio) {
        this.codigo = codigo;
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getGenero() {
        return genero;
    }

    public int getAnio() {
        return anio;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    @Override
    public String toString() {
        return codigo + " - " + titulo + " (" + genero + ", " + anio + ")";
    }
}

class Prestamo {
    private int id;
    private String usuario;
    private String codigoLibro;
    private int dias;

    public Prestamo(int id, String usuario, String codigoLibro, int dias) {
        this.id = id;
        this.usuario = usuario;
        this.codigoLibro = codigoLibro;
        this.dias = dias;
    }

    public int getId() {
        return id;
    }

    public String getUsuario() {
        return usuario;
    }

    public String getCodigoLibro() {
        return codigoLibro;
    }

    public int getDias() {
        return dias;
    }

    @Override
    public String toString() {
        return "#" + id + " " + usuario + " -> " + codigoLibro + " (" + dias + " dias)";
    }
}

public class Biblioteca {
    public static void main(String[] args) {
        System.out.println("==== Parte 1: Catalogo Hashmap ====");
        Map<String, Libro> catalogo = new HashMap<>();
        Libro[] iniciales = {
            new Libro("L-101", "Clean Code", "Programacion", 2008),
            new Libro("L-102", "Dune", "Ciencia ficcion", 1965),
            new Libro("L-103", "El Hobbit", "Fantasia", 1937),
            new Libro("L-104", "Fundacion", "Ciencia ficcion", 1951),
            new Libro("L-106", "Java Efectivo", "Programacion", 2008),
            new Libro("L-107", "Redes de Computadoras", "Redes", 2010),
            new Libro("L-109", "1984", "Distopia", 1949),
            new Libro("L-110", "Neuromante", "Ciencia ficcion", 1984)
        };

        for (Libro l : iniciales){
            //Aqui Validen si no hay duplicados
            if (!catalogo.containsKey(l.getCodigo())) {
                catalogo.put(l.getCodigo(), l);
            } else {
                System.out.println("Duplicado encontrado, no se agrego: " + l.getCodigo());
            }
        }
        System.out.println("Libros registros: " + catalogo.size());
        System.out.println("Buscar el libro L-104: " + catalogo.get("L-104"));
        //Buscar el L-999
        if(catalogo.containsKey("L-999")){
            System.out.println("Buscar el libro L-999: " + catalogo.get("L-999"));
        }else{
            System.out.println("El libro L-999 no existe");
        }

        Libro repetido = new Libro("L-104","Dracula","Novela",1950);
        if(catalogo.containsKey(repetido.getCodigo())){
            System.out.println("RECHAZADO: El libro con el codigo" + repetido.getCodigo() + " ya esta registrado");
        }else{
            catalogo.put(repetido.getCodigo(), repetido);
        }

        catalogo.get("L-103").setTitulo("El Hobbit (Edicio ilustrada)");
        System.out.println("Titulo modificado: " + catalogo.get("L-103"));

        catalogo.remove("L-110");
        System.out.println("Libro despues de la eliminacion: " + catalogo.size());

        //Parte 2 catalogo ordenado
        System.out.println("==== Parte 2: Catalogo ordenado ====");
        TreeMap<String, Libro> ordenado = new TreeMap<>();
        ordenado.putAll(catalogo);
        for (Libro l : ordenado.values()) {
            System.out.println(" " + l);
            
        }
        System.out.println("Primer codigo:" + ordenado.firstKey());
        System.out.println("Ultimo codigo:" + ordenado.lastKey());
        System.out.println("Codigos de L-102 al L-107:" + ordenado.subMap("L-102", "L-109").keySet());
        System.out.println("Anterior al L-105" + ordenado.floorKey("L-105")+ "siguiente al L-105" + ordenado.ceilingKey("L-105"));

        System.out.println("==== Parte 3: Generos, años y busquea (Set) ====");
        Set<String> generos = new HashSet<>();
        TreeSet<Integer> anios = new TreeSet<>();
        for (Libro l : catalogo.values()) {
            generos.add(l.getGenero());
            anios.add(l.getAnio());
        }
        System.out.println("Generos distintos: " + generos.size());
        System.out.println("¿Existe fantasia?: " + generos.contains("Fantasia"));
        System.out.println("Años" + anios);
        anios.remove(1937);
        System.out.println("Años sin 1937" + anios);

        Set<String> busquedas = new LinkedHashSet<>();
        String[] consultas = {"Java", "redes", "Java", "POO", "Redes", "Algoritmos"};
        for (String c : consultas) {
            busquedas.add(c);
        }
        System.out.println("Busquedas recientes (sin repetir y en orden): "+ busquedas);
        System.out.println("Busquedas distintas: " + busquedas.size());
        System.out.println("Se busco 'POO'" + busquedas.contains("POO"));
        System.out.println("==== Parte 4: Prestamos ====");
        List<Prestamo> prestamos = new ArrayList<>();
        prestamos.add(new Prestamo(1, "Ana", "L-101", 7));
        prestamos.add(new Prestamo(2, "Luis", "L-102", 14));
        prestamos.add(new Prestamo(3, "Ana", "L-107", 3));
        prestamos.add(new Prestamo(4, "Marta", "L-103", 10));
        prestamos.add(new Prestamo(5, "Luis", "L-106", 5));
        prestamos.add(new Prestamo(6, "Ana", "L-104", 21));

        for (Prestamo p : prestamos) {
            System.out.println(" " + p);
        }
        int pAna = 0;
        for (Prestamo p : prestamos) {
            if(p.getUsuario().equals("Ana")){
                pAna++;
            }
        }
        System.out.println("Prestamo de Ana: " + pAna);
        List<Integer> dias = new ArrayList<>();
        for (Prestamo p : prestamos) {
            dias.add(p.getDias());
        }
        Collections.sort(dias);
        System.out.println("Dias de menor a mayor: " + dias);
        System.out.println("Prestamo + corto " + dias.get(0) +
        "Prestamo + largo: "+ dias.get(dias.size()-1));
        Collections.sort(dias, Comparator.reverseOrder());
        System.out.println("Dias de mayor a menor: " + dias);

        for (int i = 0; i < prestamos.size(); i++) {
            if(prestamos.get(i).getId() == 4){
                prestamos.remove(i);
                break;
            } 
        }
        System.out.println("Prestamos activos actualmente: " + prestamos.size());

        System.out.println("=== PARTE 5: Lista de espera (LinkedList) ===");
        LinkedList<String> listaEspera = new LinkedList<>();
        listaEspera.add("Ana");
        listaEspera.add("Luis");
        listaEspera.add("Marta");
        String[] llegan = {"Carlos", "Luis"};
        for (String nombre : llegan) {
            if(listaEspera.contains(nombre)){
                System.out.println(nombre + " ya esta en la lista de espera");
            }else{
                listaEspera.addLast(nombre);
            }
            
        }
        listaEspera.addFirst("Sofia");
        System.out.println("Primer persona en la lista: " + listaEspera.getFirst());
        String atendida = listaEspera.removeFirst();
        System.out.println("Persona atendida: " + atendida);
        System.out.println("Fila actual: " + listaEspera);
        System.out.println("=== PARTE 6: Historial (LinkedHashMap) ===");
        Map<Integer, String> historial = new LinkedHashMap<>();
        historial.put(1, "Ana");
        historial.put(2, "Luis");
        historial.put(3, "Marta");
        historial.put(1, "Ana Torres");
        historial.remove(2);
        System.out.println(historial);
        for (Integer id : historial.keySet()) {
            System.out.println("Devolucion " + id + ": " + historial.get(id));
        }
        System.out.println("==== PARTE 7: Resumen ====");
        System.out.println("Libros en el catalogo: " + catalogo.size());
        System.out.println("Generos distintos: " + generos.size());
        System.out.println("Años distintos: " + anios.size());
        System.out.println("Prestamos activos : " + prestamos.size());
        System.out.println("Personas en espera : " + listaEspera.size());
        System.out.println("Historial de devoluciones : " + historial.size());

    }
}
