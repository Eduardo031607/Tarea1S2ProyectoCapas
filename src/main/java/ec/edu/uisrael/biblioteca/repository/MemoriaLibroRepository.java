package ec.edu.uisrael.biblioteca.repository;

import ec.edu.uisrael.biblioteca.service.Libro;
import ec.edu.uisrael.biblioteca.service.LibroRepository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MemoriaLibroRepository implements LibroRepository {

    private final Map<String, Libro> libros = new LinkedHashMap<>();

    @Override
    public void guardar(Libro libro) {
        libros.put(libro.codigo(), libro);
    }

    @Override
    public Optional<Libro> buscarPorCodigo(String codigo) {
        return Optional.ofNullable(libros.get(codigo));
    }

    @Override
    public List<Libro> listar() {
        return List.copyOf(libros.values());
    }
}
