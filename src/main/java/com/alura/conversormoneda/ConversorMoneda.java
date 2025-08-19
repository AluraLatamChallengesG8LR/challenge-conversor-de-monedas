package com.alura.conversormoneda;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;

public class ConversorMoneda {
    private final ApiClient apiClient;

    public ConversorMoneda() {
        this.apiClient = new ApiClient();
    }

    public double obtenerTasaCambio(String monedaBase, String monedaDestino)
            throws IOException, InterruptedException {

        String respuestaJson = apiClient.obtenerDatosMoneda(monedaBase, monedaDestino);

        // Parsear JSON con Gson
        JsonElement elemento = JsonParser.parseString(respuestaJson);
        JsonObject objetoRaiz = elemento.getAsJsonObject();

        // Verificar si la respuesta es exitosa
        String resultado = objetoRaiz.get("result").getAsString();
        if (!"success".equals(resultado)) {
            throw new RuntimeException("Error en la API: " +
                    objetoRaiz.get("error-type").getAsString());
        }

        // Obtener la tasa de conversión
        return objetoRaiz.get("conversion_rate").getAsDouble();
    }

    public double convertirMoneda(double cantidad, String monedaBase, String monedaDestino)
            throws IOException, InterruptedException {

        double tasa = obtenerTasaCambio(monedaBase, monedaDestino);
        return cantidad * tasa;
    }
}
