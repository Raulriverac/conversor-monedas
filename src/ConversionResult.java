import java.time.LocalDateTime;

public record ConversionResult(
        String monedaOrigen,
        String monedaDestino,
        double cantidadOriginal,
        double tasaConversion,
        double cantidadConvertida,
        LocalDateTime fechaHora // ¡6to parámetro!
) {
    // ...
}