package com.estudojava.infrastructure;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JpaUtil {
    private static final EntityManagerFactory EMF = Persistence.createEntityManagerFactory("Ian");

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