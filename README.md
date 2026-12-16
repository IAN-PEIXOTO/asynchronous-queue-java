# asynchronous-queue-java

Projeto de estudo em Java. Ele consulta um CEP na API ViaCEP e salva o resultado no PostgreSQL. A ideia é adicionar uma fila com RabbitMQ depois.

## Como funciona

Você digita um CEP no terminal. O programa consulta a API pública [ViaCEP](https://viacep.com.br) com `HttpClient`, lê a resposta com Jackson e salva o endereço no PostgreSQL com JPA/Hibernate.

O RabbitMQ já está no `docker-compose.yaml`, mas o código ainda não usa ele. Depois da fila, quero tratar erro com retry e DLQ, e adicionar testes com JUnit 5.

## Tecnologias

Java 21, Maven, PostgreSQL, Hibernate com JPA, Jackson, Lombok e Docker Compose.

## Como rodar

Você precisa de JDK 21, Maven e Docker. Copie `.env.example` para `.env` e ajuste os valores da sua máquina. Depois suba o banco e o RabbitMQ:

```sh
docker compose up -d
```

Rode a classe `com.estudojava.Main` pela sua IDE e digite um CEP, por exemplo `01001000`.
