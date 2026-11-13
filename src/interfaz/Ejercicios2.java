package interfaz;

import java.util.ArrayList;

//Creacion de las interfaces
interface Bonificable {
    double calcularBono();
}

interface Evaluable {
    String evaluar();
}

//Clase abstracta Empleado
abstract class Empleado {
    private String nombre;
    private double sueldoBase;

    public Empleado(String nombre, double sueldoBase) {
        this.nombre = nombre;
        this.sueldoBase = sueldoBase;
    }

    //Metodo abstracto para el puesto
    public abstract String puesto();

    public String getNombre() {
        return nombre;
    }


    public double getSueldoBase() {
        return sueldoBase;
    }
}

//Clase Gerente (Evaluable)
class Gerente extends Empleado implements Bonificable, Evaluable {
    public Gerente(String nombre, double sueldoBase) {
        super(nombre, sueldoBase);
    }

    @Override
    public String puesto() {
        return "Gerente";
    }

    @Override
    public double calcularBono() {
        return getSueldoBase() * 0.20;
    }

    @Override
    public String evaluar() {
        return "Excelente liderazgo y manejo de personal";
    }
}

//Clase Vendedor (no se evalúa)
class Vendedor extends Empleado implements Bonificable {
    private double ventas;

    public Vendedor(String nombre, double sueldoBase, double ventas) {
        super(nombre, sueldoBase);
        this.ventas = ventas;
    }

    @Override
    public String puesto() {
        return "Vendedor";
    }

    @Override
    public double calcularBono() {
        return this.ventas * 0.05;
    }
}

//Practicante (Evaluable y no recibe bono)
class Practicante extends Empleado implements Evaluable {
    public Practicante(String nombre, double sueldoBase) {
        super(nombre, sueldoBase);
    }

    @Override
    public String puesto() {
        return "Practicante";
    }

    @Override
    public String evaluar() {
        return "Buen trabajo en tareas asignadas y con buena aprendizaje";
    }
}

//Clase Principal para probar 
public class Ejercicios2 {
    public static void main(String[] args) {
        //Creación de listas
        ArrayList<Empleado> todosLosEmpleados = new ArrayList<>();
        ArrayList<Bonificable> soloBonificables = new ArrayList<>();
        ArrayList<Evaluable> soloEvaluables = new ArrayList<>();

        //Creacion empleados
        Gerente gerente1 = new Gerente("Carlos Pérez", 5000.0);
        Vendedor vendedor1 = new Vendedor("Ana Gómez", 2000.0, 15000.0); // 15,000 en ventas
        Practicante practicante1 = new Practicante("Luis Soto", 1000.0);

        //Llenar la lista de todos los empleados
        todosLosEmpleados.add(gerente1);
        todosLosEmpleados.add(vendedor1);
        todosLosEmpleados.add(practicante1);

        //Llenar la lista de bonificables (Gerente y Vendedor)
        soloBonificables.add(gerente1);
        soloBonificables.add(vendedor1);

        //Llenar la lista de evaluables (Gerente y Practicante)
        soloEvaluables.add(gerente1);
        soloEvaluables.add(practicante1);


        //Imprimir los puestos de todos los empleados
        System.out.println("=== PUESTOS DE TODOS LOS EMPLEADOS ===");
        for (Empleado e : todosLosEmpleados) {
            System.out.println(e.getNombre() + " --Puesto: " + e.puesto());
        }

        //Imprimir el total de bonos
        System.out.println("\n=== CÁLCULO DE TOTAL DE BONOS ===");
        double totalBonos = 0;
        for (Bonificable b : soloBonificables) {
            double bonoActual = b.calcularBono();
            totalBonos += bonoActual;
            
            // Para mostrar el nombre del empleado casteamos la interfaz a Empleado
            Empleado emp = (Empleado) b;
            System.out.println("Bono de " + emp.getNombre() + " (" + emp.puesto() + "): $" + bonoActual);
        }
        System.out.println("TOTAL GENERAL DE BONOS: $" + totalBonos);

        //Imprimir la evaluación de cada evaluable
        System.out.println("\n=== EVALUACIONES DE DESEMPEÑO ===");
        for (Evaluable ev : soloEvaluables) {
            Empleado emp = (Empleado) ev;
            System.out.println("Empleado: " + emp.getNombre() + " (" + emp.puesto() + ")");
            System.out.println("Evaluación: " + ev.evaluar());

        }
    }
}