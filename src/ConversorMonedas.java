import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.List;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Clase principal que contiene el método main, el menú, y maneja la interacción
 * con el usuario, la dependencia APIClient y la persistencia del historial.
 */
public class ConversorMonedas {

    // Dependencias y estado:
    private static HistoryManager historyManager = new HistoryManager();
    private static List<ConversionResult> history;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // !!! REEMPLAZA "TU_CLAVE_API" con tu clave real !!!
        APIClient apiClient = new APIClient("27d6b9742d8f49955df8e930");

        // CORRECCIÓN: Inicializar a un valor que NO sea la opción de salida (0)
        int opcion = -1;

        // Cargar el historial al iniciar
        history = historyManager.loadHistory();

        System.out.println("--- 🌍 Conversor de Monedas con ExchangeRate-API ---");
        System.out.println("Historial cargado: " + history.size() + " registros.");

        while (opcion != 0) {
            mostrarMenu();

            try {
                System.out.print("Ingrese una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine();

                if (opcion == 0) {
                    System.out.println("\n👋 Guardando historial y saliendo. ¡Hasta pronto!");
                    // Guardar el historial al salir
                    historyManager.saveHistory(history);
                    break;
                }

                if (opcion >= 1 && opcion <= 8) {
                    ejecutarOpcion(opcion, scanner, apiClient);
                } else if (opcion == 9) {
                    showHistory();
                } else {
                    System.out.println("Opción no válida. Intente de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.err.println("Error: Por favor, ingrese un número para la opción.");
                scanner.nextLine();
                opcion = -1; // Resetear la opción
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n-------------------------------------------------");
        System.out.println("Seleccione la conversión:");
        System.out.println("1. USD (Dólar) -> CLP (Peso Chileno)");
        System.out.println("2. CLP (Peso Chileno) -> USD (Dólar)");
        System.out.println("3. USD (Dólar) -> MXN (Peso Mexicano)");
        System.out.println("4. MXN (Peso Mexicano) -> USD (Dólar)");
        System.out.println("5. USD (Dólar) -> COP (Peso Colombiano)");
        System.out.println("6. COP (Peso Colombiano) -> USD (Dólar)");
        System.out.println("7. USD (Dólar) -> BRL (Real Brasileño)");
        System.out.println("8. BRL (Real Brasileño) -> USD (Dólar)");
        System.out.println("9. Mostrar Historial de Conversiones");
        System.out.println("0. Guardar y Salir");
        System.out.println("-------------------------------------------------");
    }

    /** Ejecuta la conversión, guarda el resultado y actualiza el historial. */
    private static void ejecutarOpcion(int opcion, Scanner scanner, APIClient apiClient) {
        String from = "", to = "";
        double cantidad = 0; // Declaración aquí para alcance global en el método

        switch (opcion) {
            case 1: from = "USD"; to = "CLP"; break;
            case 2: from = "CLP"; to = "USD"; break;
            case 3: from = "USD"; to = "MXN"; break;
            case 4: from = "MXN"; to = "USD"; break;
            case 5: from = "USD"; to = "COP"; break;
            case 6: from = "COP"; to = "USD"; break;
            case 7: from = "USD"; to = "BRL"; break;
            case 8: from = "BRL"; to = "USD"; break;
        }

        try {
            System.out.printf("Ingrese la cantidad de %s a convertir: ", from);
            cantidad = scanner.nextDouble();

            // Llama a la APIClient (retorna 6 parámetros, el último es null)
            ConversionResult resultadoTemporal = apiClient.convertir(from, to, cantidad);

            // 1. Crear el resultado FINAL, sobrescribiendo el null con la fecha/hora real
            ConversionResult finalResult = new ConversionResult(
                    resultadoTemporal.monedaOrigen(),
                    resultadoTemporal.monedaDestino(),
                    resultadoTemporal.cantidadOriginal(),
                    resultadoTemporal.tasaConversion(),
                    resultadoTemporal.cantidadConvertida(),
                    LocalDateTime.now() // ¡Añadimos la fecha y hora real!
            );

            // 2. Añadir al historial en memoria
            history.add(finalResult);

            // 3. Mostrar el resultado
            System.out.printf(
                    "\n✅ **Resultado de la Conversión**:\n" +
                            "   %.2f %s = %.2f %s\n" +
                            "   Tasa de cambio: 1 %s = %.4f %s\n" +
                            "   Hora: %s\n",
                    finalResult.cantidadOriginal(), finalResult.monedaOrigen(),
                    finalResult.cantidadConvertida(), finalResult.monedaDestino(),
                    finalResult.monedaOrigen(), finalResult.tasaConversion(), finalResult.monedaDestino(),
                    finalResult.fechaHora().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm"))
            );

        } catch (InputMismatchException e) {
            System.err.println("\n❌ Error: Por favor, ingrese una cantidad numérica válida.");
            scanner.nextLine();
        } catch (ConversionException e) {
            System.err.println("\n❌ Falla en la conversión: " + e.getMessage());
        }
    }

    /** Muestra el historial de conversiones guardado. */
    private static void showHistory() {
        if (history.isEmpty()) {
            System.out.println("\n--- 📜 HISTORIAL ---");
            System.out.println("No hay conversiones guardadas en el historial.");
            return;
        }

        System.out.println("\n--- 📜 HISTORIAL DE CONVERSIONES (Total: " + history.size() + ") ---");
        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("dd/MM/yy HH:mm");

        for (int i = 0; i < history.size(); i++) {
            ConversionResult r = history.get(i);
            System.out.printf(
                    "%d. [%s] %.2f %s -> %.2f %s (Tasa: %.4f)\n",
                    i + 1,
                    r.fechaHora().format(displayFormatter),
                    r.cantidadOriginal(), r.monedaOrigen(),
                    r.cantidadConvertida(), r.monedaDestino(),
                    r.tasaConversion()
            );
        }
        System.out.println("-------------------------------------------------");
    }
}