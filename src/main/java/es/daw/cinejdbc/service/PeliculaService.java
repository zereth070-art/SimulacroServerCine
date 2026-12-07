package es.daw.cinejdbc.service;

import es.daw.cinejdbc.dto.FiltroPeliculasDto;
import es.daw.cinejdbc.dto.PeliculaDto;
import es.daw.cinejdbc.exception.PeliculaNoEncontradaException;
import es.daw.cinejdbc.mapper.PeliculaMapper;
import es.daw.cinejdbc.model.Director;
import es.daw.cinejdbc.model.Pelicula;
import es.daw.cinejdbc.repository.DirectorRepository;
import es.daw.cinejdbc.repository.PeliculaRepository;

import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.stream.Stream;

import lombok.NonNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PeliculaService {

    private final PeliculaRepository peliculaRepository;
    private final DirectorRepository directorRepository;
    private final PeliculaMapper peliculaMapper;

    public List<PeliculaDto> buscar(FiltroPeliculasDto f) {
        Integer directorId = f.getDirectorId();
        Integer anioDesde = f.getAnioDesde();
        Integer anioHasta = f.getAnioHasta();

        Comparator<Pelicula> comparator = getComparator(f);

        Stream<Pelicula> stream= peliculaRepository.findAll().stream()
                .filter(p -> directorId == null || p.getDirector().getId().equals(directorId))
                .filter(p -> anioDesde == null || p.getFechaEstreno().getYear() >= anioDesde)
                .filter(p -> anioHasta == null || p.getFechaEstreno().getYear() < anioHasta)
                .filter(p -> f.getTitulo() == null || f.getTitulo().isBlank()
                        || p.getTitulo().toLowerCase().contains(f.getTitulo().toLowerCase()))
                .filter(p -> f.getDirector() == null || f.getDirector().isBlank()
                        || p.getDirector().getNombre().toLowerCase().contains(f.getDirector().toLowerCase()))
                .filter(p -> f.getEntradasMin() == null || p.getEntradas() >= f.getEntradasMin())
                .sorted(comparator);
            if (f.getLimite() != null){
                stream = stream.limit(f.getLimite());
            }

            return  stream.map(peliculaMapper::toDto).toList();

    }
    private static Comparator<Pelicula> getComparator(FiltroPeliculasDto f) {
        Comparator<Pelicula> porTitulo = Comparator.comparing(Pelicula::getTitulo, String.CASE_INSENSITIVE_ORDER);
        String orden = f.getOrden();

        if ("titulo".equals(orden)) {
            return porTitulo;
        } else if ("entradas".equals(orden)) {
            return Comparator.comparingInt(Pelicula::getEntradas).reversed().thenComparing(porTitulo);
        } else if ("director".equals(orden)) {
            return Comparator.comparing((Pelicula p) -> p.getDirector().getNombre(), String.CASE_INSENSITIVE_ORDER)
                    .thenComparing(porTitulo);
        }
        return Comparator.comparing(Pelicula::getFechaEstreno).reversed();   // estreno, por defecto
    }

    public PeliculaDto buscarPorCodigo(String codigo) {
        Pelicula pelicula = peliculaRepository.findByCodigo(codigo)
                .orElseThrow(() -> new PeliculaNoEncontradaException(codigo));
        return peliculaMapper.toDto(pelicula);
    }

    public void crear(PeliculaDto dto) {
        Pelicula pelicula = new Pelicula();
        pelicula.setCodigo(dto.getCodigo());
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setFechaEstreno(dto.getFechaEstreno());
        pelicula.setEntradas(dto.getEntradas());
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new IllegalArgumentException("El director indicado no existe"));
        pelicula.setDirector(director);
        peliculaRepository.save(pelicula);
    }

    public void actualizar(PeliculaDto dto) {
        Pelicula pelicula = peliculaRepository.findByCodigo(dto.getCodigo())
                .orElseThrow(() -> new PeliculaNoEncontradaException(dto.getCodigo()));
        pelicula.setTitulo(dto.getTitulo());
        pelicula.setFechaEstreno(dto.getFechaEstreno());
        pelicula.setEntradas(dto.getEntradas());
        Director director = directorRepository.findById(dto.getDirectorId())
                .orElseThrow(() -> new IllegalArgumentException("El director indicado no existe"));
        pelicula.setDirector(director);
        peliculaRepository.update(pelicula);
    }

    public void borrar(String codigo) {
        Pelicula pelicula = peliculaRepository.findByCodigo(codigo)
                .orElseThrow(() -> new PeliculaNoEncontradaException(codigo));
        peliculaRepository.delete(pelicula.getId());
    }

    public void vender(String codigo, int cantidad) {
        peliculaRepository.vender(codigo, cantidad);
    }

}
