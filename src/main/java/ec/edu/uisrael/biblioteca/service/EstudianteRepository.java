package ec.edu.uisrael.biblioteca.service;

import java.util.List;
import java.util.Optional;

public interface EstudianteRepository {
    void guardar(Estudiante estudiante);

    Optional<Estudiante> buscarPorCedula(String cedula);

    List<Estudiante> listar();
}
