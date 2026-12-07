package es.daw.cinejdbc.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class DirectorDto {

    private Integer id;

    @NotBlank(message = "{director.nombre.obligatorio}")
    @Size(max = 100, message = "{director.nombre.tamano}")
    private String nombre;
}
