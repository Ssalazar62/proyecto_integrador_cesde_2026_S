package co.edu.cesde.ga.exception;

/**
 * Excepción base para errores de negocio del sistema académico.
 */
public class BusinessException extends RuntimeException {

    public BusinessException(String message) {
        super(message);
    }

    public BusinessException(String message, Throwable cause) {
        super(message, cause);
    }
}
