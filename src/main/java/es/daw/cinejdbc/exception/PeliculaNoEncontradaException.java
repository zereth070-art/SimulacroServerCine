package es.daw.cinejdbc.exception;

public class PeliculaNoEncontradaException extends RuntimeException {
    public PeliculaNoEncontradaException(String codigo) {
        super("No se ha encontrado la película con código " + codigo);
    }
}
