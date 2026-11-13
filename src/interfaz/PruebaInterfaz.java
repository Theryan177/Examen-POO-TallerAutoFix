package interfaz;

import java.util.ArrayList;

abstract class Animal{
    private String nombre;
    public Animal(String nombre){
        this.nombre = nombre;
    }
    public String getNombre(){
        return nombre;
    }
    public abstract String sonido();
}
interface Volador {
    void volar();  
}
interface Nadador{
    void nadar();
}
class Pato extends Animal implements Volador, Nadador{
    public Pato(String nombre){
        super(nombre);
    }
    @Override 
    public String sonido(){
        return "cuac";
    }
    @Override 
    public void volar(){
        System.out.println(getNombre()+ " vuela bajito");
    }
    @Override 
    public void nadar(){
        System.out.println(getNombre()+ " nada en el estanque");
    }
}
class Pez extends Animal implements Nadador{
    public Pez(String nombre){
        super(nombre);
    }
    @Override 
    public String sonido(){
        return "glugluglu";
    }
    @Override 
    public void nadar(){
        System.out.println(getNombre()+ " nada en el oceano");
    }
}
class Avion implements Volador{
    @Override 
    public void volar(){
        System.out.println("El avion despega");
    }
}
public class PruebaInterfaz{
    public static void main(String[] args) {
        ArrayList<Volador> voladores = new ArrayList<>();
        voladores.add(new Pato("Donald"));
        voladores.add(new Avion());

        for (Volador v: voladores){
            v.volar();
        }
        /*Animal pato = new Pato("Donald");
        System.out.println(pato.sonido());*/
    }
}