package co.edu.cesde.ga.exception;

/**
 * Se lanza cuando los datos de una entidad no pasan la validación.
 */
public class ValidationException extends BusinessException {

    private final String field;

    public ValidationException(String field, String message) {
        super("Campo '" + field + "': " + message);
        this.field = field;
    }

    public ValidationException(String message) {
        super(message);
        this.field = null;
    }

    public String getField() {
        return field;
    }
}
