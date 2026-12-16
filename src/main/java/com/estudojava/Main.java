package com.estudojava;
import com.estudojava.client.ViaCepClient;
import com.estudojava.dto.ViaCepResposta;
import com.estudojava.model.Endereco;
import com.estudojava.repository.EnderecoRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Scanner;


public  class Main {
    public static void main(String[] args){

        try {
            ObjectMapper mapper = new ObjectMapper(); // cria o objeto mapper para converter objetos java para jason ou vice versa
            Scanner scanner = new Scanner(System.in); // cria o objeto scanner que é pra puxar os dados
            ViaCepClient client = new ViaCepClient(); // cria o objeto client pra se conectar com a API
            EnderecoRepository repository = new EnderecoRepository();
            Endereco endereco = new Endereco();

            System.out.println("Digite um cep que você gostaria de buscar:\n");
            String cep = scanner.next();
            String cepClient = client.buscar(cep);
            ViaCepResposta resposta = mapper.readValue(cepClient, ViaCepResposta.class);
            System.out.println(resposta.cep());
            endereco.setCep(resposta.cep());
            repository.salvarEndereco(endereco);
        }
        catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}