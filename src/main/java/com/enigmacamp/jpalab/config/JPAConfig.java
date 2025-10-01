package com.enigmacamp.jpalab.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAConfig {

    private static final String PERSISTENCE_UNIT_NAME = "jpa-lab-pu";
    private static EntityManagerFactory emf;

    private JPAConfig() {}

    private static EntityManagerFactory getEntityManagerFactory() {
        try {
            emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
        } catch (Exception e) {
            System.out.println("Failed to initialize EntityManagerFactory...  " + e.getMessage() );
            throw new RuntimeException("Could not create EntityManagerFactory", e);
        }
        return emf;
    }

    public static EntityManager connect() {
        return getEntityManagerFactory().createEntityManager();
    }

    public static void disconnect() {
        if(emf != null && emf.isOpen()){
            emf.close();
        }
    }

}
