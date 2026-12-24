package ec.edu.uisrael.biblioteca.repository;

import ec.edu.uisrael.biblioteca.service.Estudiante;
import ec.edu.uisrael.biblioteca.service.EstudianteRepository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MemoriaEstudianteRepository implements EstudianteRepository {

    private final Map<String, Estudiante> estudiantes = new LinkedHashMap<>();

    @Override
    public void guardar(Estudiante estudiante) {
        estudiantes.put(estudiante.cedula(), estudiante);
    }

    @Override
    public Optional<Estudiante> buscarPorCedula(String cedula) {
        return Optional.ofNullable(estudiantes.get(cedula));
    }

    @Override
    public List<Estudiante> listar() {
        return List.copyOf(estudiantes.values());
    }
}
