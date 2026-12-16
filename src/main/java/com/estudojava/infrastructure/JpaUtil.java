package com.estudojava.infrastructure;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.Map;

public class JpaUtil {
    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("Ian", Map.of("jakarta.persistence.jdbc.url", jdbcUrl(), "jakarta.persistence.jdbc.user", env("DB_USER"), "jakarta.persistence.jdbc.password", env("DB_PASSWORD")));

    public static EntityManager getEntityManager() {
        return EMF.createEntityManager();
    }

    public static void close() {
        if (EMF.isOpen()) {
            EMF.close();
        }
    }

    private static String env(String nome){
        String nomeenv = System.getenv(nome);
        if (nomeenv == null){
            throw new IllegalStateException("falta configurar a chave: " + nome);
        }
        return nomeenv;
    }

    private static String jdbcUrl(){
        String baseurl = "jdbc:postgresql://" + env("DB_HOST") + ":" + env("DB_PORT") + "/" + env("DB_NAME");
        return baseurl;
    }
}