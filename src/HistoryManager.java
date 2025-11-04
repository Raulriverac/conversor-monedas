import org.json.JSONArray;
import org.json.JSONObject;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase que gestiona la persistencia del historial de conversiones en un archivo JSON local.
 */
public class HistoryManager {

    private final String FILENAME = "historial.json";
    private final DateTimeFormatter formatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    /** Carga el historial desde el archivo JSON. */
    public List<ConversionResult> loadHistory() {
        List<ConversionResult> history = new ArrayList<>();
        File file = new File(FILENAME);

        if (!file.exists() || file.length() == 0) {
            return history; // Devuelve una lista vacía si el archivo no existe o está vacío
        }

        try {
            String content = Files.readString(Paths.get(FILENAME));
            JSONArray jsonArray = new JSONArray(content);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject json = jsonArray.getJSONObject(i);

                // Deserialización: reconstruir el objeto ConversionResult
                ConversionResult result = new ConversionResult(
                        json.getString("monedaOrigen"),
                        json.getString("monedaDestino"),
                        json.getDouble("cantidadOriginal"),
                        json.getDouble("tasaConversion"),
                        json.getDouble("cantidadConvertida"),
                        LocalDateTime.parse(json.getString("fechaHora"), formatter)
                );
                history.add(result);
            }
        } catch (IOException e) {
            System.err.println("Error al leer el archivo de historial: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error al parsear el historial JSON: " + e.getMessage());
        }
        return history;
    }

    /** Guarda la lista completa del historial en el archivo JSON. */
    public void saveHistory(List<ConversionResult> history) {
        JSONArray jsonArray = new JSONArray();

        for (ConversionResult result : history) {
            JSONObject json = new JSONObject();
            // Serialización: convertir el objeto a JSON
            json.put("monedaOrigen", result.monedaOrigen());
            json.put("monedaDestino", result.monedaDestino());
            json.put("cantidadOriginal", result.cantidadOriginal());
            json.put("tasaConversion", result.tasaConversion());
            json.put("cantidadConvertida", result.cantidadConvertida());
            json.put("fechaHora", result.fechaHora().format(formatter)); // Formato de fecha
            jsonArray.put(json);
        }

        try (FileWriter file = new FileWriter(FILENAME)) {
            file.write(jsonArray.toString(4)); // toString(4) para formato legible (indentación)
            file.flush();
        } catch (IOException e) {
            System.err.println("Error al escribir el historial: " + e.getMessage());
        }
    }
}
