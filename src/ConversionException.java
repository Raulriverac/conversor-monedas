/**
 * Excepción personalizada (RuntimeException) para errores específicos de la conversión
 * (ej. error de red, clave API inválida, moneda no válida, etc.).
 */
public class ConversionException extends RuntimeException {
    public ConversionException(String message) {
        super(message);
    }
}