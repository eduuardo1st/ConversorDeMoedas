package br.com.eduuardo1st.conversordemoedas.view;

import br.com.eduuardo1st.conversordemoedas.service.ApiClient;
import br.com.eduuardo1st.conversordemoedas.service.Conversor;

import java.util.Scanner;

public class Menu {
    private ApiClient apiClient = new ApiClient();
    private Scanner leitura = new Scanner(System.in);

    public void exibirMenu() {
        int opcao = -1;

        while (opcao != 0) {
            System.out.println("\n*************************************************");
            System.out.println("Seja bem-vindo/a ao Conversor de Moedas!");
            System.out.println("Escolha uma opção válida:");
            System.out.println("1) Dólar (USD) => Real Brasileiro (BRL)");
            System.out.println("2) Real Brasileiro (BRL) => Dólar (USD)");
            System.out.println("3) Euro (EUR) => Real Brasileiro (BRL)");
            System.out.println("4) Real Brasileiro (BRL) => Euro (EUR)");
            System.out.println("5) Peso Argentino (ARS) => Real Brasileiro (BRL)");
            System.out.println("6) Real Brasileiro (BRL) => Peso Argentino (ARS)");
            System.out.println("0) Sair");
            System.out.println("*************************************************");
            System.out.print("Escolha uma opção: ");

            opcao = leitura.nextInt();

            if (opcao >= 1 && opcao <= 6) {
                System.out.print("Digite o valor que deseja converter: ");
                double valor = leitura.nextDouble();

                String moedaOrigem = "";
                String moedaDestino = "";

                // O switch apenas define as siglas baseadas na escolha
                switch (opcao) {
                    case 1:
                        moedaOrigem = "USD";
                        moedaDestino = "BRL";
                        break;
                    case 2:
                        moedaOrigem = "BRL";
                        moedaDestino = "USD";
                        break;
                    case 3:
                        moedaOrigem = "EUR";
                        moedaDestino = "BRL";
                        break;
                    case 4:
                        moedaOrigem = "BRL";
                        moedaDestino = "EUR";
                        break;
                    case 5:
                        moedaOrigem = "ARS";
                        moedaDestino = "BRL";
                        break;
                    case 6:
                        moedaOrigem = "BRL";
                        moedaDestino = "ARS";
                        break;
                }

                try {
                    Conversor conversor = new Conversor();

                    double resultadoFinal = conversor.realizarConversao(moedaOrigem, moedaDestino, valor);

                    System.out.printf("Valor %.2f [%s] corresponde ao valor final de => %.2f [%s]\n",
                            valor, moedaOrigem, resultadoFinal, moedaDestino);
                } catch (Exception e) {
                    System.out.println("Ocorreu um erro ao realizar a conversão. Verifique sua conexão.");
                }

            } else if (opcao != 0) {
                System.out.println("Opção inválida! Escolha um número de 0 a 6.");
            }
        }
        System.out.println("Saindo do conversor. Até logo!");
    }
}