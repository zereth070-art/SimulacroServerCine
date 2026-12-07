package es.daw.cinejdbc.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import lombok.Data;

@Data
public class FiltroPeliculasDto {

    private Integer directorId;

    @Min(value = 1000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioDesde;

    @Min(value = 1000, message = "{filtro.anio.rango}")
    @Max(value = 2100, message = "{filtro.anio.rango}")
    private Integer anioHasta;
//    titulo, director, entradasMin, orden, limite
    private  String titulo;
    private String director;
    private  Integer entradasMin;
    private Integer limite;
    private String orden;
}

