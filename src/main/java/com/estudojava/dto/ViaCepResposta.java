package com.estudojava.dto;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public record ViaCepResposta (String cep, String logradouro, String complemento, String bairro, String localidade, String uf, String estado, String ibge) {


}
