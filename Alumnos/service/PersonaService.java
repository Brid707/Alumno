package Alumnos.service;

import Alumnos.model.Persona;
import Alumnos.model.Alumno;
import Alumnos.repository.PersonaRepository;
import java.util.List;

// Service → capa de negocio
public class PersonaService {

    // Dependencia del repository
    private PersonaRepository repository;

    // Constructor recibe el repository
    public PersonaService(PersonaRepository repository) {
        this.repository = repository;
    }

    // Crear alumno
    public void agregarAlumno(String nombre, String matricula, int edad) {

        // Creamos alumno y lo guardamos
        repository.guardar(new Alumno(nombre, matricula, edad));
    }

    // Listar personas
    public List<Persona> listarPersonas() {
        return repository.listar();
    }

    // Eliminar alumno
    public void eliminarAlumno(String matricula) {
        repository.eliminarPorMatricula(matricula);
    }

    // Modificar alumno
    public void modificarAlumno(String matricula, String nombre, int edad) {
        repository.actualizar(matricula, nombre, edad);
    }

    // Eliminar todo
    public void eliminarTodos() {
        repository.eliminarTodos();
    }
}
