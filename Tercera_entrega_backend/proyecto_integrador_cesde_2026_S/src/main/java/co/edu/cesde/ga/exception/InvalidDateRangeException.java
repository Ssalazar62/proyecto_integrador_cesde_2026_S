package co.edu.cesde.ga.exception;

/**
 * Se lanza cuando el rango de fechas de un Period es inválido.
 */
public class InvalidDateRangeException extends BusinessException {

    public InvalidDateRangeException() {
        super("La fecha de inicio debe ser anterior a la fecha de fin del período.");
    }

    public InvalidDateRangeException(String message) {
        super(message);
    }
}
