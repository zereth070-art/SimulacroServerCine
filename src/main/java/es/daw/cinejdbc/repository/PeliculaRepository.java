package es.daw.cinejdbc.repository;

import es.daw.cinejdbc.model.Pelicula;
import java.util.List;
import java.util.Optional;

public interface PeliculaRepository {
    Optional<Pelicula> findById(int id);
    Optional<Pelicula> findByCodigo(String codigo);
    List<Pelicula> findAll();
    Pelicula save(Pelicula pelicula);
    void update(Pelicula pelicula);
    void delete(int id);
    long countByDirectorId(int directorId);
    void vender(String codigo,int cantidad);
}
