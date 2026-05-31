package co.edu.cesde.ga.exception;

/**
 * Se lanza cuando la nota ingresada está fuera del rango permitido (0.0 – 5.0).
 */
public class InvalidScoreException extends BusinessException {

    public InvalidScoreException(double score) {
        super("La nota " + score + " no es válida. Debe estar entre 0.0 y 5.0.");
    }
}
