package co.edu.cesde.ga.exception;

/**
 * Se lanza cuando no se encuentra una entidad en el repositorio.
 */
public class EntityNotFoundException extends BusinessException {

    public EntityNotFoundException(String entity, Long id) {
        super("No se encontró " + entity + " con ID: " + id);
    }

    public EntityNotFoundException(String message) {
        super(message);
    }
}
