package ec.edu.uisrael.biblioteca.service;

/** Ejemplar físico de un libro. Cada ejemplar tiene su propio código. */
public record Libro(String codigo, String titulo, String autor) {

    public Libro {
        if (codigo == null || codigo.isBlank()) {
            throw new IllegalArgumentException("El código es obligatorio");
        }
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título es obligatorio");
        }
        if (autor == null || autor.isBlank()) {
            throw new IllegalArgumentException("El autor es obligatorio");
        }
    }
}
