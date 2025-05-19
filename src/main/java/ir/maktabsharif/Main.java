package ir.maktabsharif;


import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;

public class Main {
    void main() {
EntityManager entityManager= Persistence.createEntityManagerFactory("default").createEntityManager();
    }
}