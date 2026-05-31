package co.edu.cesde.ga.exception;

/**
 * Se lanza cuando se intenta registrar una entidad que ya existe.
 */
public class DuplicateEntityException extends BusinessException {

    public DuplicateEntityException(String entity, String field, String value) {
        super("Ya existe un/a " + entity + " con " + field + ": " + value);
    }

    public DuplicateEntityException(String message) {
        super(message);
    }
}
