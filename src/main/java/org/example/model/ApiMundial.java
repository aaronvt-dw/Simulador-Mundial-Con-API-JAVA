package org.example.model;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

import com.google.gson.Gson;
import org.example.model.api.PartidoApi;
import org.example.model.api.RespuestaApi;

public class ApiMundial {

    public String obtenerResultadosAPI() {
        String urlApi = "https://worldcup26.ir/get/games";

        try {
            HttpClient cliente = HttpClient.newHttpClient();

            HttpRequest peticion = HttpRequest.newBuilder()
                    .uri(URI.create(urlApi))

                    .header("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/124.0.0.0 Safari/537.36")
                    .header("Accept", "application/json") //Formato JSON
                    .GET()
                    .build();

            HttpResponse<String> respuesta = cliente.send(peticion, HttpResponse.BodyHandlers.ofString());

            return respuesta.body();

        } catch (Exception e) {
            return "Error al intentar conectar con la API: " + e.getMessage();
        }
    }

    public List<PartidoApi> obtenerPartidosMundial() {
        String json = obtenerResultadosAPI();

        // 🚨 CHIVATO DE DEBUG: Imprimimos qué nos está respondiendo el servidor
        System.out.println("\n--- TEXTO CRUDO DEL SERVIDOR ---");
        System.out.println(json);
        System.out.println("--------------------------------\n");

        if (json.startsWith("Error")) {
            return null;
        }

        try {
            Gson gson = new Gson();
            RespuestaApi respuesta = gson.fromJson(json, RespuestaApi.class);

            // Si la respuesta es nula o no tiene la lista "games", devolvemos null
            if (respuesta == null || respuesta.getGames() == null) {
                return null;
            }

            return respuesta.getGames();

        } catch (Exception e) {
            System.err.println("Error de Gson al intentar leer el JSON: " + e.getMessage());
            return null;
        }
    }
}

