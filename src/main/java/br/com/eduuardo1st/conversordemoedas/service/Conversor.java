package br.com.eduuardo1st.conversordemoedas.service;

public class Conversor {
    private ApiClient apiClient = new ApiClient();

    public double realizarConversao (String moedaOrigem, String moedaDestino, double valor) {
        double taxa = apiClient.buscarTaxa(moedaOrigem, moedaDestino);
        return valor * taxa;
    }
}
