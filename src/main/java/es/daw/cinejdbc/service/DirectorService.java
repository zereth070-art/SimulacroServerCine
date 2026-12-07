package es.daw.cinejdbc.service;

import es.daw.cinejdbc.dto.DirectorDto;
import es.daw.cinejdbc.exception.DirectorConPeliculasException;
import es.daw.cinejdbc.model.Director;
import es.daw.cinejdbc.repository.DirectorRepository;
import es.daw.cinejdbc.repository.PeliculaRepository;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class DirectorService {

    private final DirectorRepository directorRepository;
    private final PeliculaRepository peliculaRepository;

    public List<Director> listar() {
        return directorRepository.findAll();
    }

    public DirectorDto buscarPorId(int id) {
        Director director = directorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El director indicado no existe"));
        DirectorDto dto = new DirectorDto();
        dto.setId(director.getId());
        dto.setNombre(director.getNombre());
        return dto;
    }

    public void crear(DirectorDto dto) {
        Director director = new Director();
        director.setNombre(dto.getNombre());
        directorRepository.save(director);
    }

    public void actualizar(DirectorDto dto) {
        Director director = directorRepository.findById(dto.getId())
                .orElseThrow(() -> new IllegalArgumentException("El director indicado no existe"));
        director.setNombre(dto.getNombre());
        directorRepository.update(director);
    }

    public void borrar(int id) {
        directorRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("El director indicado no existe"));
        if (peliculaRepository.countByDirectorId(id) > 0) {
            throw new DirectorConPeliculasException();
        }
        directorRepository.delete(id);
    }

    public void listarEstadisticas(String nombre) {
        directorRepository.listarEstadisticas(nombre);
    }
}
