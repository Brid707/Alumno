package Alumnos.model;

// Clase base del sistema.
// Sirve como plantilla para futuras clases como Alumno o Profesor.
public class Persona {

    // protected → permite acceso a clases hijas (herencia)
    protected String nombre;

    // Matrícula única de la persona
    protected String matricula;

    // Constructor → se ejecuta cuando creamos un objeto Persona
    public Persona(String nombre, String matricula) {

        // this.nombre → atributo del objeto actual
        this.nombre = nombre;

        // Guardamos matrícula
        this.matricula = matricula;
    }

    // Método para obtener el nombre
    public String getNombre() {
        return nombre;
    }

    // Método para obtener matrícula
    public String getMatricula() {
        return matricula;
    }

    // Método para modificar el nombre
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método que define cómo se imprime el objeto
    @Override
    public String toString() {
        return "Nombre: " + nombre + " | Matrícula: " + matricula;
    }
}
