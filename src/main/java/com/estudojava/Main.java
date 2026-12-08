package com.estudojava;
import com.estudojava.client.ViaCepClient;
import com.estudojava.dto.ViaCepResposta;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Scanner;


public  class Main {
    public static void main(String[] args){

        try {
            ObjectMapper mapper = new ObjectMapper(); // cria o objeto mapper para converter objetos java para jason ou vice versa
            Scanner scanner = new Scanner(System.in); // cria o objeto scanner que é pra puxar os dados
            ViaCepClient client = new ViaCepClient(); // cria o objeto client pra se conectar com a API


            System.out.println("Digite um cep que você queira:\n");
            String cep = scanner.next();
            String cepCliente = client.buscar(cep);
            ViaCepResposta resposta = mapper.readValue(cepCliente, ViaCepResposta.class);
            System.out.println(resposta);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }

    }
}
