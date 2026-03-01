package app;

import com.google.gson.JsonObject;
import service.ExchangeRateService;

import java.util.Scanner;

public class ConversorApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        ExchangeRateService service = new ExchangeRateService();

        while (true) {

            System.out.println("\n=== BIENVENIDO AL CONVERSOR DE MONEDAS ===");
            System.out.println("1 - USD (Dólar)");
            System.out.println("2 - ARS (Peso Argentino)");
            System.out.println("3 - BRL (Real)");
            System.out.println("4 - COP (Peso Colombiano)");
            System.out.println("5 - PYG (Guaraní)");
            System.out.println("6 - EUR (Euro)");
            System.out.println("7 - SALIR");

            System.out.print("Elige la moneda ORIGEN: ");
            int opcionOrigen = scanner.nextInt();

            if (opcionOrigen == 7) {
                System.out.println("Saliendo del programa...");
                break;
            }

            if (opcionOrigen < 1 || opcionOrigen > 7) {
                System.out.println("Opción inválida. Intenta nuevamente.");
                continue;
            }

            System.out.print("Elige la moneda DESTINO: ");
            int opcionDestino = scanner.nextInt();

            if (opcionDestino == 7) {
                System.out.println("Saliendo del programa...");
                break;
            }

            if (opcionDestino < 1 || opcionDestino > 7) {
                System.out.println("Opción inválida. Intenta nuevamente.");
                continue;
            }

            if (opcionOrigen == opcionDestino) {
                System.out.println("La moneda de origen y destino no pueden ser iguales.");
                continue;
            }

            System.out.print("Ingresa el monto a convertir: ");
            double monto = scanner.nextDouble();

            String monedaOrigen = obtenerCodigo(opcionOrigen);
            String monedaDestino = obtenerCodigo(opcionDestino);

            try {
                JsonObject datos = service.obtenerDatos(monedaOrigen);                JsonObject conversionRates = datos.getAsJsonObject("conversion_rates");

                double tasa = conversionRates.get(monedaDestino).getAsDouble();
                double resultado = monto * tasa;

                System.out.println("\nResultado:");
                System.out.println(monto + " " + monedaOrigen + " = " + resultado + " " + monedaDestino);

            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }

        scanner.close();
    }

    private static String obtenerCodigo(int opcion) {
        switch (opcion) {
            case 1: return "USD";
            case 2: return "ARS";
            case 3: return "BRL";
            case 4: return "COP";
            case 5: return "PYG";
            case 6: return "EUR";
            default: return "";
        }
    }
}