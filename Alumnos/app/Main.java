package Alumnos.app;

import Alumnos.model.Alumno;
import Alumnos.repository.PersonaRepository;
import Alumnos.repository.PersonaRepositoryImpl;
import Alumnos.service.PersonaService;

import java.util.Scanner; // permite leer datos del usuario

// Clase principal del programa
public class Main {

    // Creamos servicio del sistema
    private static PersonaService service =
            new PersonaService(new PersonaRepositoryImpl());

    // Scanner para leer teclado
    private static Scanner sc = new Scanner(System.in);

    // Método principal
    public static void main(String[] args) {

        int opcion; // variable del menú

        // ciclo del programa
        do {

            mostrarMenu(); // mostrar opciones

            opcion = sc.nextInt(); // leer número
            sc.nextLine(); // limpiar buffer

            // switch controla opciones del usuario
            switch (opcion) {

                case 1 -> agregarAlumno(); // crear
                case 2 -> listarAlumnos(); // leer
                case 3 -> eliminarAlumno(); // eliminar
                case 4 -> modificarAlumno(); // actualizar
                case 5 -> eliminarTodos(); // eliminar todo
                case 6 -> System.out.println("Saliendo...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 6); // repetir hasta salir
    }

    // Mostrar menú
    private static void mostrarMenu() {
        System.out.println("\n=== MENÚ ===");
        System.out.println("1. Agregar alumno");
        System.out.println("2. Listar alumnos");
        System.out.println("3. Eliminar alumno por matrícula");
        System.out.println("4. Modificar alumno por matrícula");
        System.out.println("5. Eliminar todos los alumnos");
        System.out.println("6. Salir");
        System.out.print("Elige una opción: ");
    }

    // Crear alumno
    private static void agregarAlumno() {

        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();

        System.out.print("Edad: ");
        int edad = sc.nextInt();

        service.agregarAlumno(nombre, matricula, edad);
    }

    // Mostrar alumnos
    private static void listarAlumnos() {

        // forEach imprime cada elemento
        service.listarPersonas().forEach(System.out::println);
    }

    // Eliminar alumno
    private static void eliminarAlumno() {

        System.out.print("Matrícula a eliminar: ");
        String matricula = sc.nextLine();

        service.eliminarAlumno(matricula);
    }

    // Modificar alumno
    private static void modificarAlumno() {

        System.out.print("Matrícula: ");
        String matricula = sc.nextLine();

        System.out.print("Nuevo nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Nueva edad: ");
        int edad = sc.nextInt();

        service.modificarAlumno(matricula, nombre, edad);
    }

    // Eliminar todos
    private static void eliminarTodos() {
        service.eliminarTodos();
    }
}
