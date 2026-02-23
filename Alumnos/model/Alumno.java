package Alumnos.model;

// Alumno hereda de Persona
// extends = herencia
public class Alumno extends Persona {

    // Atributo propio del alumno
    private int edad;

    // Constructor del alumno
    public Alumno(String nombre, String matricula, int edad) {

        // super llama al constructor de Persona
        super(nombre, matricula);

        // Guardamos edad
        this.edad = edad;
    }

    // Obtener edad
    public int getEdad() {
        return edad;
    }

    // Cambiar edad
    public void setEdad(int edad) {
        this.edad = edad;
    }

    // Define cómo se imprime un alumno
    @Override
    public String toString() {

        // super.toString() usa lo de Persona
        return super.toString() + " | Edad: " + edad;
    }
}
