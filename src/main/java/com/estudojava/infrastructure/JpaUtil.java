package com.estudojava.infrastructure;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

public class JpaUtil {

    private static final EntityManagerFactory emf = Persistence.createEntityManagerFactory(
            "Ian",
            Map.of(
                    "jakarta.persistence.jdbc.url", jdbcUrl(),
                    "jakarta.persistence.jdbc.user", env("DB_USER"),
                    "jakarta.persistence.jdbc.password", env("DB_PASSWORD")
            )
    );

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }

    private static String jdbcUrl() {
        return "jdbc:postgresql://" + env("DB_HOST") + ":" + env("DB_PORT") + "/" + env("DB_NAME");
    }

    private static String env(String nome) {
        String valor = System.getenv(nome);
        if (valor == null || valor.isBlank()) {
            throw new IllegalStateException("Variável de ambiente ausente: " + nome);
        }
        return valor;
    }
}
