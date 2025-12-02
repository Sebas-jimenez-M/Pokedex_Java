package Classes;

import com.google.gson.Gson;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class PokeApiService {

    private class ApiResponse {
        String name;
        int id;
        List<TypeSlot> types;
        List<AbilitySlot> abilities;
    }
    private class TypeSlot { TypeInfo type; }
    private class TypeInfo { String name; }
    private class AbilitySlot { AbilityInfo ability; }
    private class AbilityInfo { String name; }

    public Legendari buscarPokemon(String busqueda) {
        String url = "https://pokeapi.co/api/v2/pokemon/" + busqueda.toLowerCase();

        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            if (response.statusCode() == 200) {
                Gson gson = new Gson();
                ApiResponse apiData = gson.fromJson(response.body(), ApiResponse.class);

                String nombre = apiData.name;
                int numero = apiData.id;

                String type1 = apiData.types.get(0).type.name;
                String type2 = (apiData.types.size() > 1) ? apiData.types.get(1).type.name : null;

                String habilidad = (apiData.abilities.size() > 0)
                        ? apiData.abilities.get(0).ability.name
                        : "Ninguna";

                
                return new Legendari(habilidad, nombre, type1, type2, numero, 1);
            }

        } catch (Exception e) {
            System.out.println("Error de conexión: " + e.getMessage());
        }
        return null; // Si falla
    }
}
