/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package foreach;

/**
 *
 * @author garci
 */
public class Main {
    public static void main(String[] args) {
        Alumnos[] grupo = {
            new Alumnos("Ana", 9.8),
            new Alumnos("Jose", 8.7),
            new Alumnos("Juan", 7.0), 
        };
        System.out.println("======= Foreach =======");
        for(Alumnos alum : grupo){
            System.out.println("Nombre: " + alum.getNombre()
            + " y Promedio: " + alum.getPromedio());  
        }
        System.out.println("======= For normal =======");
        for (int i = 0; i < grupo.length; i++) {
            System.out.println("Nombre: " + grupo[i].getNombre()
            + " y Promedio: " + grupo[i].getPromedio());
        }
    }

}
