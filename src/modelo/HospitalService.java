package modelo;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;

public class HospitalService {
    
    private final String URL = "https://practica-ii-ezla.onrender.com/hospitales";
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();

    public List<Hospital> obtenerTodos() throws Exception {
        HttpRequest req = HttpRequest.newBuilder().uri(URI.create(URL)).GET().build();
        HttpResponse<String> res = client.send(req, HttpResponse.BodyHandlers.ofString());
        return gson.fromJson(res.body(), new TypeToken<List<Hospital>>() {}.getType());
    }

    public void crear(Hospital h) throws Exception {
        String json = gson.toJson(h);
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(URL))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();
        client.send(req, HttpResponse.BodyHandlers.ofString());
    }

    public void actualizar(Hospital h) throws Exception {
        String json = gson.toJson(h);
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(URL + "/" + h.getId())) 
                .header("Content-Type", "application/json")
                .PUT(HttpRequest.BodyPublishers.ofString(json))
                .build();
        client.send(req, HttpResponse.BodyHandlers.ofString());
    }

    public void eliminar(int id) throws Exception {
        HttpRequest req = HttpRequest.newBuilder()
                .uri(URI.create(URL + "/" + id)) 
                .DELETE()
                .build();
        client.send(req, HttpResponse.BodyHandlers.ofString());
    }
}