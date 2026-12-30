package ec.edu.uisrael.biblioteca.service;

import java.time.LocalDate;
import java.util.Objects;
import java.util.Optional;

/** Préstamo de un ejemplar a un estudiante. */
public class Prestamo {

    private final int id;
    private final Estudiante estudiante;
    private final Libro libro;
    private final LocalDate fechaPrestamo;
    private final LocalDate fechaLimite;
    private LocalDate fechaDevolucion;
    private EstadoPrestamo estado;

    public Prestamo(int id, Estudiante estudiante, Libro libro,
                    LocalDate fechaPrestamo, LocalDate fechaLimite) {
        this.id = id;
        this.estudiante = Objects.requireNonNull(estudiante, "El estudiante es obligatorio");
        this.libro = Objects.requireNonNull(libro, "El libro es obligatorio");
        this.fechaPrestamo = Objects.requireNonNull(fechaPrestamo, "La fecha de préstamo es obligatoria");
        this.fechaLimite = Objects.requireNonNull(fechaLimite, "La fecha límite es obligatoria");
        if (fechaLimite.isBefore(fechaPrestamo)) {
            throw new IllegalArgumentException("La fecha límite no puede ser anterior al préstamo");
        }
        this.estado = EstadoPrestamo.ACTIVO;
    }

    public void registrarDevolucion(LocalDate fecha) {
        Objects.requireNonNull(fecha, "La fecha de devolución es obligatoria");
        if (estado == EstadoPrestamo.DEVUELTO) {
            throw new IllegalStateException("El préstamo ya fue devuelto");
        }
        if (fecha.isBefore(fechaPrestamo)) {
            throw new IllegalArgumentException("La devolución no puede ser anterior al préstamo");
        }
        this.fechaDevolucion = fecha;
        this.estado = EstadoPrestamo.DEVUELTO;
    }

    public int getId() {
        return id;
    }

    public Estudiante getEstudiante() {
        return estudiante;
    }

    public Libro getLibro() {
        return libro;
    }

    public LocalDate getFechaPrestamo() {
        return fechaPrestamo;
    }

    public LocalDate getFechaLimite() {
        return fechaLimite;
    }

    /** Vacío mientras el libro no se haya devuelto. */
    public Optional<LocalDate> getFechaDevolucion() {
        return Optional.ofNullable(fechaDevolucion);
    }

    public EstadoPrestamo getEstado() {
        return estado;
    }
}
