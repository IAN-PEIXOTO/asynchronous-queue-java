package com.estudojava.repository;
import com.estudojava.model.Endereco;
import jakarta.persistence.EntityManager;
import static com.estudojava.infrastructure.JpaUtil.getEntityManager;

public class EnderecoRepository {
    public void salvarEndereco (Endereco endereco){
        EntityManager connectionBank = getEntityManager();
        try {
            connectionBank.getTransaction().begin();
            connectionBank.persist(endereco);
            connectionBank.getTransaction().commit();
        } catch (Exception e) {
            connectionBank.getTransaction().rollback();
            System.out.println("failed");
            throw new RuntimeException(e);
        }
        finally {
            connectionBank.close();
        }
    }
}
