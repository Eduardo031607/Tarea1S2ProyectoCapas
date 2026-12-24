package ec.edu.uisrael.biblioteca.repository;

import ec.edu.uisrael.biblioteca.service.EstadoPrestamo;
import ec.edu.uisrael.biblioteca.service.Prestamo;
import ec.edu.uisrael.biblioteca.service.PrestamoRepository;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public class MemoriaPrestamoRepository implements PrestamoRepository {

    private final Map<Integer, Prestamo> prestamos = new LinkedHashMap<>();

    @Override
    public int siguienteId() {
        return prestamos.size() + 1;
    }

    @Override
    public void guardar(Prestamo prestamo) {
        prestamos.put(prestamo.getId(), prestamo);
    }

    @Override
    public Optional<Prestamo> buscarPorId(int id) {
        return Optional.ofNullable(prestamos.get(id));
    }

    @Override
    public List<Prestamo> buscarPorCedula(String cedula) {
        return prestamos.values().stream()
                .filter(p -> p.getEstudiante().cedula().equals(cedula))
                .toList();
    }

    @Override
    public Optional<Prestamo> buscarActivoPorLibro(String codigoLibro) {
        return prestamos.values().stream()
                .filter(p -> p.getEstado() == EstadoPrestamo.ACTIVO)
                .filter(p -> p.getLibro().codigo().equals(codigoLibro))
                .findFirst();
    }
}
