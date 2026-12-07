package es.daw.cinejdbc.model;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {
    private Integer id;
    private String codigo;
    private String titulo;
    private Director director;
    private LocalDate fechaEstreno;
    private Integer entradas;
}
