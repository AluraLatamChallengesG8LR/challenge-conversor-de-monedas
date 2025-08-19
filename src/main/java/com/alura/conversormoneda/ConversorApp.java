package com.alura.conversormoneda;

import java.io.IOException;
import java.util.Scanner;

public class ConversorApp {
    private static final ConversorMoneda conversor = new ConversorMoneda();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Conversor de Monedas ===");
        eleccionUserMenu();
    }

    public static void eleccionUserMenu() {
        while (true) {
            mostrarMenu();
            int opcion = scanner.nextInt();

            try {
                switch (opcion) {
                    case 1 -> convertir("USD", "ARS");
                    case 2 -> convertir("ARS", "USD");
                    case 3 -> convertir("USD", "BRL");
                    case 4 -> convertir("BRL", "USD");
                    case 5 -> convertir("USD", "COP");
                    case 6 -> convertir("COP", "USD");
                    case 7 -> conversionPersonalizada();
                    case 8 -> {
                        System.out.println("¡Gracias por usar el conversor!");
                        return;
                    }
                    default -> System.out.println("Opción no válida");
                }
            } catch (IOException | InterruptedException e) {
                System.err.println("Error al conectar con la API: " + e.getMessage());
            } catch (Exception e) {
                System.err.println("Error: " + e.getMessage());
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println("\n--- Selecciona una opción ---");
        System.out.println("1. Dólar (USD) a Peso Argentino (ARS)");
        System.out.println("2. Peso Argentino (ARS) a Dólar (USD)");
        System.out.println("3. Dólar (USD) a Real Brasileño (BRL)");
        System.out.println("4. Real Brasileño (BRL) a Dólar (USD)");
        System.out.println("5. Dólar (USD) a Peso Colombiano (COP)");
        System.out.println("6. Peso Colombiano (COP) a Dólar (USD)");
        System.out.println("7. Conversión personalizada");
        System.out.println("8. Salir");
        System.out.print("Opción: ");
    }

    private static void convertir(String monedaBase, String monedaDestino)
            throws IOException, InterruptedException {

        System.out.printf("Ingresa la cantidad en %s: ", monedaBase);
        double cantidad = scanner.nextDouble();

        double resultado = conversor.convertirMoneda(cantidad, monedaBase, monedaDestino);
        double tasa = conversor.obtenerTasaCambio(monedaBase, monedaDestino);

        System.out.printf("%.2f %s = %.2f %s%n",
                cantidad, monedaBase, resultado, monedaDestino);
        System.out.printf("Tasa de cambio: 1 %s = %.4f %s%n",
                monedaBase, tasa, monedaDestino);
    }

    private static void conversionPersonalizada() throws IOException, InterruptedException {
        System.out.print("Moneda base (ej: USD): ");
        String monedaBase = scanner.next().toUpperCase();

        System.out.print("Moneda destino (ej: EUR): ");
        String monedaDestino = scanner.next().toUpperCase();

        convertir(monedaBase, monedaDestino);
    }
}
