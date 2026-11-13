package arraylist;
import java.util.ArrayList;
import java.util.Scanner;

class Alumno {
    private  final String nombre;
    private int edad;
    private boolean pagoCompleto;

    public Alumno(String nombre, int edad, boolean pagoCompleto) {
        this.nombre = nombre;
        this.edad = edad;
        this.pagoCompleto = pagoCompleto;
    }

    public String getNombre() { return nombre; }
    public int getEdad() { return edad; }
    public boolean getPagoCompleto() { return pagoCompleto; }
    public void setPagoCompleto(boolean pagoCompleto) { this.pagoCompleto = pagoCompleto; }
    public void setEdad(int edad) { this.edad = edad; }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años, pago: " + (pagoCompleto ? "completo" : "pendiente") + ")";
    }
}

public class Taller_1 {

    public static final int CAPACIDAD_MAX = 20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Alumno> inscritos = new ArrayList<>();

        int opcion;
        //Menu de opciones 
        do {
            System.out.println("\n========== MENÚ DE OPCIONES DE TALLER ==========");
            System.out.println("1. Agregar alumno");
            System.out.println("2. Agregar alumno prioritario (al inicio)");
            System.out.println("3. Mostrar lista de alumnos");
            System.out.println("4. Buscar y actualizar estado de pago");
            System.out.println("5. Corregir edad de un alumno");
            System.out.println("6. Ver estadísticas del grupo (menores de 12, pendientes, promedio y mayor)");
            System.out.println("7. Eliminar alumnos con pago pendiente");
            System.out.println("8. Salir");
            System.out.print("Seleccione una opción: ");

            //Validacion de unicamente numeros
            while (!sc.hasNextInt()) {
                System.out.print("Por favor, ingrese un número válido: ");
                sc.next();
            }
            opcion = sc.nextInt();
            sc.nextLine();
            
            //Opciones seleccionables con metodos
            switch (opcion) {
                case 1:
                    agregarAlumno(inscritos, sc, false);
                    break;
                case 2:
                    agregarAlumno(inscritos, sc, true);
                    break;
                case 3:
                    mostrarListaVertical(inscritos);
                    break;
                case 4:
                    actualizarPago(inscritos, sc);
                    break;
                case 5:
                    corregirEdad(inscritos, sc);
                    break;
                case 6:
                    mostrarEstadisticas(inscritos);
                    break;
                case 7:
                    eliminarPendientes(inscritos);
                    break;
                case 8:
                    System.out.println("====Saliendo del programa====");
                    break;
                default:
                    System.out.println("Opción invalida. Intente de nuevo.");
            }
        } while (opcion != 8);

        sc.close();

    }

    // Método sustituyendo el uso de indexOf 
    public static int buscarIndicePorNombre(ArrayList<Alumno> lista, String nombre) {
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getNombre().equalsIgnoreCase(nombre)) {
                return i; 
            }
        }
        return -1; // si no encuentra el nombre retorna
    }

    // Método para mostrar la lista
    public static void mostrarListaVertical(ArrayList<Alumno> lista) {
        System.out.println("\n=== ALUMNOS INSCRITOS ===");
        if (lista.isEmpty()) {
            System.out.println("No hay alumnos inscritos");
            return;
        }
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i));
        }
        System.out.println("Total de inscritos: " + lista.size());
        System.out.println("Lugares disponibles: " + (CAPACIDAD_MAX - lista.size()) + " de " + CAPACIDAD_MAX);
    }

    // Método para agregar alumnos 
    public static void agregarAlumno(ArrayList<Alumno> lista, Scanner sc, boolean prioritario) {
        //Evalua que no sobrepase el limite
        if (lista.size() >= CAPACIDAD_MAX) {
            System.out.println("Error: Capacidad máxima alcanzada (" + CAPACIDAD_MAX + " alumnos).");
            return;
        }

        System.out.print("Ingrese el nombre del alumno: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        while (!sc.hasNextInt()) {
            System.out.print("Ingrese una edad válida: ");
            sc.next();
        }
        int edad = sc.nextInt();

        System.out.print("¿Pago completo? (true/false): ");
        while (!sc.hasNextBoolean()) {
            System.out.print("Responda true o false: ");
            sc.next();
        }
        boolean pagoCompleto = sc.nextBoolean();
        sc.nextLine();

        //Crea un nuevo obejto de clase alumno
        Alumno nuevoAlumno = new Alumno(nombre, edad, pagoCompleto);

        if (prioritario) {
            lista.add(0, nuevoAlumno);
            System.out.println("Alumno ingresado con prioridad en la posición 0.");
        } else {
            lista.add(nuevoAlumno);
            System.out.println("Alumno ingresado exitosamente.");
        }
    }

    // Actualiza el estado de pago de un alumno
    public static void actualizarPago(ArrayList<Alumno> lista, Scanner sc) {
        //Evalua que la lista no este vacia
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }


        System.out.print("Ingrese el nombre del alumno a buscar: ");
        String nombre = sc.nextLine();

        //Utiliza metodo externo
        int indice = buscarIndicePorNombre(lista, nombre);
        if (indice != -1) {
            lista.get(indice).setPagoCompleto(true);
            System.out.println("El pago de " + lista.get(indice).getNombre() + " se marco como completo.");
        } else {
            System.out.println("El alumno " + nombre + " no está inscrito.");
        }
    }

    // Corregir la edad de un alumno
    public static void corregirEdad(ArrayList<Alumno> lista, Scanner sc) {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }

        System.out.print("Ingrese el nombre del alumno a corregir: ");
        String nombre = sc.nextLine();

        //Utilisa un metodo externo
        int indice = buscarIndicePorNombre(lista, nombre);
        if (indice != -1) {
            System.out.print("Ingrese la nueva edad: ");
            //Evalua que no sea texto o algo invalido
            while (!sc.hasNextInt()) {
                System.out.print("Ingrese una edad válida: ");
                sc.next();
            }
            int nuevaEdad = sc.nextInt();
            sc.nextLine();

            lista.get(indice).setEdad(nuevaEdad);
            System.out.println("Edad de " + lista.get(indice).getNombre() + " actualizada a " + nuevaEdad + " años");
        } else {
            System.out.println("El alumno " + nombre + "     no fue encontrado.");
        }
    }
        
    // Muestra las estadísticas (menores de 12, pendientes, promedio y mayor)
    public static void mostrarEstadisticas(ArrayList<Alumno> lista) {
        //Evalua si la lista esta vacia
        if (lista.isEmpty()) {
            System.out.println("No hay datos para mostrar ");
            return;
        }

        int pendientes = 0;
        int mayorEdad = -1;
        double sumaEdades = 0;
        String alumnoMayor = "";

        //Recorre y evalua 3 casos menores de 12 estado de pago y alumno mayor
        System.out.println("\n=== GRUPO INFANTIL (menores de 12 años) ===");
        for (Alumno alum : lista) {
            if (alum.getEdad() < 12) {
                System.out.println(alum.getNombre() + " (" + alum.getEdad() + " años)");
            }

            if (!alum.getPagoCompleto()) {
                pendientes++;
            }

            sumaEdades += alum.getEdad();

            if (alum.getEdad() > mayorEdad) {
                mayorEdad = alum.getEdad();
                alumnoMayor = alum.getNombre();
            }
        }

        double edadPromedio = (int) sumaEdades / lista.size();

        //Imprime destadisticas
        System.out.println("\n=== RESUMEN GENERAL ===");
        System.out.println("Alumnos con pago pendiente: " + pendientes);
        System.out.printf("Edad promedio del grupo: %.2f años%n", edadPromedio);
        System.out.println("Alumno de mayor edad: " + alumnoMayor + " (" + mayorEdad + " años)");
    }

    // Elimina alumnos cuyo pago esté pendiente
    public static void eliminarPendientes(ArrayList<Alumno> lista) {
        if (lista.isEmpty()) {
            System.out.println("La lista está vacía.");
            return;
        }

        int eliminados = 0;
        //Recorre asia atras para no saltar alumnos     
        for (int i = lista.size() - 1; i >= 0; i--) {
            if (!lista.get(i).getPagoCompleto()) {
                lista.remove(i);
                eliminados++;
            }
        }
        System.out.println("Se eliminaron " + eliminados + " alumnos con pago pendiente.");
    }  
}