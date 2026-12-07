package es.daw.cinejdbc.exception;

public class DirectorConPeliculasException extends RuntimeException {
    public DirectorConPeliculasException() {
        super("No se puede borrar el director porque tiene películas asociadas");
    }
}
