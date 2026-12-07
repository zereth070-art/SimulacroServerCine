package es.daw.cinejdbc.exception;

public class AccesoDatosException extends RuntimeException {
    public AccesoDatosException(String message, Throwable cause) {
        super(message, cause);
    }

    public AccesoDatosException(String message) {
        super(message);
    }

    public static class VentaNoRealizadoException extends RuntimeException {
        public VentaNoRealizadoException(String message) {
            super(message);
        }
    }
}
