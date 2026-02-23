package Alumnos.repository;

import Alumnos.model.Persona;
import java.util.List; // estructura de lista

// Interface → contrato que obliga a implementar métodos
public interface PersonaRepository {

    // Guardar persona (CREATE)
    void guardar(Persona persona);

    // Obtener lista (READ)
    List<Persona> listar();

    // Eliminar por matrícula (DELETE)
    void eliminarPorMatricula(String matricula);

    // Actualizar datos (UPDATE)
    void actualizar(String matricula, String nuevoNombre, int nuevaEdad);

    // Eliminar todo
    void eliminarTodos();
}