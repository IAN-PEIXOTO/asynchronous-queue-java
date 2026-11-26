package com.estudojava;
import com.estudojava.infrastructure.JpaUtil;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.persistence.EntityManager;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;


ObjectMapper mapper = new ObjectMapper();
public static class HttpRequests {
    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in); // classe do scanner
        EntityManager em = JpaUtil.getEntityManager(); // classe do JPA pra sincronizar com o banco
            System.out.println("Digite um cep que você quer");
            String cep = scanner.next();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(STR."https://viacep.com.br/ws/\{cep}/json/"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(
                    request,
                    HttpResponse.BodyHandlers.ofString()
            );



    }
}