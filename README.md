# asynchronous-queue-java

Projeto de estudo em Java para praticar back-end na prática: consulta de CEP em uma API externa, persistência em PostgreSQL com JPA/Hibernate e, nas próximas etapas, processamento assíncrono com fila (RabbitMQ).

## O que o projeto faz hoje

1. Lê um CEP digitado no terminal.
2. Consulta a API pública [ViaCEP](https://viacep.com.br) com `HttpClient` e imprime o JSON retornado.
3. Tem a entidade `ConsultaCep` e a configuração de JPA/Hibernate com PostgreSQL prontas (a tabela é criada automaticamente).

## Status

| Etapa | Situação |
|---|---|
| Consulta HTTP ao ViaCEP | Feito |
| Entidade JPA e conexão com PostgreSQL | Feito |
| Ler o JSON (Jackson) e extrair os campos do endereço | Próximo |
| Salvar a consulta no banco, com transação | Planejado |
| Fila com RabbitMQ (envio e consumo) | Planejado |
| Retry e tratamento de falhas (DLQ) | Planejado |
| Migrações com Flyway e testes com JUnit 5 | Planejado |

O RabbitMQ já está no `docker-compose.yaml`, mas ainda não é usado pelo código.

## Tecnologias

- Java 21
- Maven
- PostgreSQL 17 e RabbitMQ 4 (via Docker Compose)
- Hibernate 7 e JPA (Jakarta Persistence)
- Lombok
- API ViaCEP

## Estrutura

```
src/main/java/com/estudojava/
├── Main.java              # entrada: lê o CEP e chama a API
├── infrastructure/        # criação do EntityManager (JPA)
└── model/ConsultaCep.java # entidade da tabela consulta_cep
src/main/resources/
└── META-INF/persistence.xml  # configuração do JPA e do banco
```

## Como rodar

Pré-requisitos: JDK 21, Maven e Docker.

1. Suba o PostgreSQL e o RabbitMQ:
   ```sh
   docker compose up -d
   ```
2. Execute a classe `com.estudojava.Main` pela sua IDE (por exemplo, IntelliJ).
3. Digite um CEP, como `01001000`, e veja o endereço retornado.

O usuário e a senha do banco ficam no `docker-compose.yaml` e no `persistence.xml`. É um projeto de estudo e o banco só aceita conexões locais.

## O que estou praticando aqui

Consumo de APIs HTTP, mapeamento objeto-relacional com JPA, uso de banco em contêiner e, em seguida, mensageria assíncrona.
