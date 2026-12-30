package ec.edu.uisrael.biblioteca.service;

import java.util.List;
import java.util.Optional;

public interface PrestamoRepository {
    /** Identificador que le corresponde al próximo préstamo. */
    int siguienteId();

    void guardar(Prestamo prestamo);

    Optional<Prestamo> buscarPorId(int id);

    /** Historial completo (activos y devueltos) de un estudiante. */
    List<Prestamo> buscarPorCedula(String cedula);

    /** Préstamo activo de un ejemplar; vacío si está disponible. */
    Optional<Prestamo> buscarActivoPorLibro(String codigoLibro);
}
