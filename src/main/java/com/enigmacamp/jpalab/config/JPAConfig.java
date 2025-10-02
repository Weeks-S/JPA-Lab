package com.enigmacamp.jpalab.config;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Slf4j
public class JPAConfig {

    private static final Logger logger =  LoggerFactory.getLogger(JPAConfig.class);
    private static final String PERSISTENCE_UNIT_NAME = "jpa-lab-pu";
    private static EntityManagerFactory emf;

    private static EntityManagerFactory getEntityManagerFactory() {
        try {
            if(emf == null) {
                emf = Persistence.createEntityManagerFactory(PERSISTENCE_UNIT_NAME);
                logger.info("JPAConfig created");
            }
        } catch (Exception e) {
            logger.error("Failed JPAConfig getEntityManagerFactory... {}", e.getMessage());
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
