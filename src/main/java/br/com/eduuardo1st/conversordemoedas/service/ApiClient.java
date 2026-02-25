package br.com.eduuardo1st.conversordemoedas.service;

import br.com.eduuardo1st.conversordemoedas.model.Moeda;
import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class ApiClient {
    private static final String BASE_URL = "https://v6.exchangerate-api.com/v6/30729f30423f826b9350b90c/pair/";

    public double buscarTaxa(String moedaBase, String moedaAlvo) {
        String urlFinal = BASE_URL + moedaBase + "/" + moedaAlvo;

        try {
            Gson gson = new Gson();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(urlFinal))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            Moeda minhaMoeda = gson.fromJson(response.body(), Moeda.class);

            return minhaMoeda.conversion_rate();
        } catch (IOException | InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
