package es.daw.cinejdbc.mapper;

import es.daw.cinejdbc.dto.PeliculaDto;
import es.daw.cinejdbc.model.Pelicula;
import org.springframework.stereotype.Component;

@Component
public class PeliculaMapper {

    public PeliculaDto toDto(Pelicula pelicula) {
        PeliculaDto dto = new PeliculaDto();
        dto.setCodigo(pelicula.getCodigo());
        dto.setTitulo(pelicula.getTitulo());
        dto.setFechaEstreno(pelicula.getFechaEstreno());
        dto.setEntradas(pelicula.getEntradas());
        if (pelicula.getDirector() != null) {
            dto.setDirectorId(pelicula.getDirector().getId());
            dto.setDirectorNombre(pelicula.getDirector().getNombre());
        }
        dto.setEdicion(true);
        return dto;
    }
}
