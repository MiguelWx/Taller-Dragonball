package dragonball_ed;

import org.apache.commons.collections4.queue.*;
import org.apache.logging.log4j.Logger;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Arrays;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import dragonball_ed.Servicios.CensoRazas;
import dragonball_ed.Servicios.RastreadorDePoder;
import dragonball_ed.Servicios.TorneoDelPoder;


public class App {
    public static void main(String[] args) {
        String apiUrl = "https://dragonball-api.com/api/characters";

        try {
            // Crear cliente HTTP
            HttpClient client = HttpClient.newHttpClient();

            // Crear solicitud HTTP
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(apiUrl))
                    .GET()
                    .header("Accept", "application/json")
                    .build();

            // Enviar solicitud y obtener respuesta
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            // Analizar la respuesta JSON
            Gson gson = new Gson();
            JsonObject jsonResponse = gson.fromJson(response.body(), JsonObject.class);

            // Extraer la lista de criptomonedas
            PersonajesDBZ[] personajesArray = gson.fromJson(
                    jsonResponse.getAsJsonArray("items"), PersonajesDBZ[].class);

            // Convertir el array a una lista
            List<PersonajesDBZ> personajesDBZ = Arrays.asList(personajesArray);

            // Imprimir las criptomonedas
            personajesDBZ.forEach(System.out::println);

            TorneoDelPoder torneoDelPoder = new TorneoDelPoder();
            torneoDelPoder.registrarParticipantes(personajesDBZ);
            torneoDelPoder.mostrarEnfrentamientos();
            CensoRazas censoRazas = new CensoRazas();
            censoRazas.registrarRazas(personajesDBZ);
            censoRazas.mostrarCenso();  
            RastreadorDePoder rastreadorDePoder = new RastreadorDePoder();
            rastreadorDePoder.escanearPoderosos(personajesDBZ);
            rastreadorDePoder.mostrarResultados();

        } catch (Exception e) {
            System.err.println("Error al consumir la API: " + e.getMessage());
        }
    }

    
}