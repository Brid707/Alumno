package Alumnos.repository;

import Alumnos.model.Persona;
import Alumnos.model.Alumno;
import java.util.ArrayList; // implementación de lista
import java.util.List;

// Implementa la interfaz
public class PersonaRepositoryImpl implements PersonaRepository {

    // Lista donde se guardan los alumnos en memoria
    private List<Persona> lista = new ArrayList<>();

    // CREATE → guardar persona
    @Override
    public void guardar(Persona persona) {

        // add agrega elemento a la lista
        lista.add(persona);
    }

    // READ → obtener lista completa
    @Override
    public List<Persona> listar() {

        // devuelve toda la lista
        return lista;
    }

    // DELETE por matrícula
    @Override
    public void eliminarPorMatricula(String matricula) {

        // removeIf elimina si cumple condición
        lista.removeIf(p -> p.getMatricula().equals(matricula));
    }

    // UPDATE → modificar alumno
    @Override
    public void actualizar(String matricula, String nuevoNombre, int nuevaEdad) {

        // recorrer lista
        for (Persona p : lista) {

            // verificar matrícula y tipo Alumno
            if (p.getMatricula().equals(matricula) && p instanceof Alumno) {

                // cambiar nombre
                p.setNombre(nuevoNombre);

                // casteo → convertir Persona a Alumno
                ((Alumno) p).setEdad(nuevaEdad);
            }
        }
    }

    // DELETE ALL
    @Override
    public void eliminarTodos() {

        // clear borra toda la lista
        lista.clear();
    }
}
