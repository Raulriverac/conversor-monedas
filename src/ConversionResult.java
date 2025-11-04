/**
 * Clase de modelo (Record) para almacenar los datos de la conversión.
 * Todos los campos son inmutables, asegurando un fuerte encapsulamiento de los datos.
 */
public record ConversionResult(
        String monedaOrigen,
        String monedaDestino,
        double cantidadOriginal,
        double tasaConversion,
        double cantidadConvertida
) {
    // El Record genera automáticamente el constructor y los métodos de acceso.
}