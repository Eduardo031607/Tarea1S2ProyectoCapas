package ec.edu.uisrael.biblioteca.service;

import java.util.List;
import java.util.Optional;

public interface LibroRepository {
    void guardar(Libro libro);

    Optional<Libro> buscarPorCodigo(String codigo);

    List<Libro> listar();
}
