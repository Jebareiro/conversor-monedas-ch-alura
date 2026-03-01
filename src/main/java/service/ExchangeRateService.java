package service;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ExchangeRateService {

    // Tomamos la API key de la variable de entorno
    private static final String API_KEY = System.getenv("EXCHANGE_API_KEY");

    public JsonObject obtenerDatos(String base) throws Exception {

        // Validamos que la variable de entorno esté definida
        if (API_KEY == null || API_KEY.isBlank()) {
            throw new RuntimeException(
                    "No se encontró la API Key. Configura la variable de entorno EXCHANGE_API_KEY."
            );
        }

        // Construimos la URL de la API
        String url = "https://v6.exchangerate-api.com/v6/"
                + API_KEY
                + "/latest/"
                + base;

        // Creamos cliente HTTP
        HttpClient cliente = HttpClient.newHttpClient();

        // Creamos la solicitud GET
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();

        // Enviamos la solicitud y obtenemos respuesta
        HttpResponse<String> response =
                cliente.send(request, HttpResponse.BodyHandlers.ofString());

        // Validamos código HTTP
        if (response.statusCode() != 200) {
            throw new Exception("Error al obtener datos de la API: "
                    + response.statusCode());
        }

        // Parseamos la respuesta JSON y la devolvemos
        return JsonParser.parseString(response.body()).getAsJsonObject();
    }
}