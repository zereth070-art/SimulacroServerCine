package es.daw.cinejdbc.repository;

import es.daw.cinejdbc.dto.EstadisticaDirectorDto;
import es.daw.cinejdbc.model.Director;
import java.util.List;
import java.util.Optional;

public interface DirectorRepository {
    List<Director> findAll();
    Optional<Director> findById(int id);
    Director save(Director director);
    void update(Director director);
    void delete(int id);

    List<EstadisticaDirectorDto> listarEstadisticas(String nombre);
}
