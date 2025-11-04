import org.json.JSONObject;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

/**
 * Clase auxiliar que gestiona la conexión a la API externa (ExchangeRate-API).
 * Lanza ConversionException ante fallos.
 */
class APIClient {
    // Encapsulamiento: campos privados y finales
    private final String API_KEY;
    private final String API_URL_BASE = "https://v6.exchangerate-api.com/v6/";

    /** Constructor que recibe la clave API. */
    public APIClient(String apiKey) {
        this.API_KEY = apiKey;
    }

    /**
     * Realiza la conversión y retorna un objeto de resultado.
     * @throws ConversionException Si ocurre un error de red o un error reportado por la API.
     */
    public ConversionResult convertir(String from, String to, double amount) throws ConversionException {
        String fullUrl = API_URL_BASE + API_KEY + "/pair/" + from + "/" + to;

        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(fullUrl))
                    .GET()
                    .build();

            HttpClient client = HttpClient.newHttpClient();
            HttpResponse<String> response = client.send(
                    request, HttpResponse.BodyHandlers.ofString()
            );

            if (response.statusCode() != 200) {
                // Lanza excepción si el estado HTTP no es 200
                throw new ConversionException("Error HTTP " + response.statusCode() + " al conectar con la API.");
            }

            JSONObject jsonObject = new JSONObject(response.body());

            if (!"success".equalsIgnoreCase(jsonObject.getString("result"))) {
                // Lanza excepción si la API reporta un fallo (ej: clave inválida)
                String errorType = jsonObject.optString("error-type", "Desconocido");
                throw new ConversionException("Fallo de la API: " + errorType);
            }

            double tasaConversion = jsonObject.getDouble("conversion_rate");
            double cantidadConvertida = amount * tasaConversion;

            // Retorna el Record con 6 parámetros, usando 'null' para la fecha/hora temporalmente
            return new ConversionResult(
                    from,
                    to,
                    amount,
                    tasaConversion,
                    cantidadConvertida,
                    null // <--- AÑADE ESTE 'null'
            );

        } catch (IOException e) {
            throw new ConversionException("Error de red o I/O: " + e.getMessage());
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new ConversionException("La solicitud fue interrumpida.");
        } catch (Exception e) {
            // Captura errores de JSON (problema al parsear)
            throw new ConversionException("Error al procesar la respuesta (JSON o API): " + e.getMessage());
        }
    }
}