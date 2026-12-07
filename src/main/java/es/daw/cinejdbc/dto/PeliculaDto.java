package es.daw.cinejdbc.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

@Data
public class PeliculaDto {

    @NotBlank(message = "{pelicula.codigo.obligatorio}")
    @Pattern(regexp = "\\d{8}", message = "{pelicula.codigo.formato}")
    private String codigo;

    private boolean edicion;

    @NotBlank(message = "{pelicula.titulo.obligatorio}")
    @Size(max = 150, message = "{pelicula.titulo.tamano}")
    private String titulo;

    @NotNull(message = "{pelicula.director.obligatorio}")
    private Integer directorId;

    private String directorNombre;

    @NotNull(message = "{pelicula.fecha.obligatoria}")
    @PastOrPresent(message = "{pelicula.fecha.pasada}")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    private LocalDate fechaEstreno;

    @NotNull(message="{pelicula.entradas.obligatoria}")
    @Min(value = 0, message = "{pelicula.entradas.minimo}")
    @Max(value = 500,  message = "{pelicula.entradas.maximo}")
    private Integer entradas;

}
