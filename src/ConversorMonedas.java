import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Clase principal que contiene el método main, el menú, y maneja la interacción
 * con el usuario y la dependencia APIClient.
 */
public class ConversorMonedas {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        // !!! REEMPLAZA "TU_CLAVE_API" con tu clave real !!!
        APIClient apiClient = new APIClient("27d6b9742d8f49955df8e930");
        int opcion = 0;

        System.out.println("--- 🌍 Conversor de Monedas con ExchangeRate-API ---");

        while (opcion != 9) {
            mostrarMenu();

            try {
                System.out.print("Ingrese una opción: ");
                opcion = scanner.nextInt();
                scanner.nextLine();

                if (opcion == 9) {
                    System.out.println("\n👋 Saliendo del conversor. ¡Hasta pronto!");
                    break;
                }

                // Ahora acepta opciones de 1 a 8
                if (opcion >= 1 && opcion <= 8) {
                    ejecutarOpcion(opcion, scanner, apiClient);
                } else {
                    System.out.println("Opción no válida. Intente de nuevo.");
                }

            } catch (InputMismatchException e) {
                System.err.println("Error: Por favor, ingrese un número para la opción.");
                scanner.nextLine();
                opcion = 0;
            }
        }

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n-------------------------------------------------");
        System.out.println("Seleccione la conversión:");
        // Opciones solicitadas por el usuario:
        System.out.println("1. USD (Dólar) -> CLP (Peso Chileno)");
        System.out.println("2. CLP (Peso Chileno) -> USD (Dólar)");
        System.out.println("3. USD (Dólar) -> MXN (Peso Mexicano)");
        System.out.println("4. MXN (Peso Mexicano) -> USD (Dólar)");
        System.out.println("5. USD (Dólar) -> COP (Peso Colombiano)");
        System.out.println("6. COP (Peso Colombiano) -> USD (Dólar)");
        System.out.println("7. USD (Dólar) -> BRL (Real Brasileño)");
        System.out.println("8. BRL (Real Brasileño) -> USD (Dólar)");
        System.out.println("9. Salir");
        System.out.println("-------------------------------------------------");
    }

    /** Ejecuta la conversión capturando la excepción personalizada. */
    private static void ejecutarOpcion(int opcion, Scanner scanner, APIClient apiClient) {
        String from = "", to = "";

        switch (opcion) {
            case 1: from = "USD"; to = "CLP"; break;
            case 2: from = "CLP"; to = "USD"; break;
            case 3: from = "USD"; to = "MXN"; break;
            case 4: from = "MXN"; to = "USD"; break;
            case 5: from = "USD"; to = "COP"; break; // NUEVO: Peso Colombiano
            case 6: from = "COP"; to = "USD"; break; // NUEVO: Peso Colombiano
            case 7: from = "USD"; to = "BRL"; break;
            case 8: from = "BRL"; to = "USD"; break;
        }

        try {
            System.out.printf("Ingrese la cantidad de %s a convertir: ", from);
            double cantidad = scanner.nextDouble();

            // Llama a la APIClient. Si falla, lanza ConversionException.
            ConversionResult resultado = apiClient.convertir(from, to, cantidad);

            // Si no se lanzó excepción, es exitoso:
            System.out.printf(
                    "\n✅ **Resultado de la Conversión**:\n" +
                            "   %.2f %s = %.2f %s\n" +
                            "   Tasa de cambio: 1 %s = %.4f %s\n",
                    resultado.cantidadOriginal(), resultado.monedaOrigen(),
                    resultado.cantidadConvertida(), resultado.monedaDestino(),
                    resultado.monedaOrigen(), resultado.tasaConversion(), resultado.monedaDestino()
            );

        } catch (InputMismatchException e) {
            System.err.println("\n❌ Error: Por favor, ingrese una cantidad numérica válida.");
            scanner.nextLine();
        } catch (ConversionException e) {
            // Captura la excepción personalizada lanzada por APIClient
            System.err.println("\n❌ Falla en la conversión: " + e.getMessage());
        }
    }
}