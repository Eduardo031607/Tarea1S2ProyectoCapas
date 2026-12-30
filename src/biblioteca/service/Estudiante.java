package ec.edu.uisrael.biblioteca.service;

/** Estudiante que puede solicitar libros. La cédula lo identifica. */
public record Estudiante(String cedula, String nombreCompleto, String carrera) {

    public Estudiante {
        if (cedula == null || !cedula.matches("\\d{10}")) {
            throw new IllegalArgumentException("La cédula debe tener 10 dígitos numéricos");
        }
        if (nombreCompleto == null || nombreCompleto.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        if (carrera == null || carrera.isBlank()) {
            throw new IllegalArgumentException("La carrera es obligatoria");
        }
    }
}
