package com.enigmacamp.jpalab;

import com.enigmacamp.jpalab.config.JPAConfig;
import com.enigmacamp.jpalab.model.User;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityManager;

import java.util.List;

public class App {
    public static void main(String[] args) {
        //TODO
        /*
         * 1. Create an Entity Element
         * 2. Create an Entity Manager
         * 3. Connect to persistence.xml
         */

            var em = JPAConfig.connect();
            var tx = em.getTransaction();
            //Transaction variable
    //        if(em != null) {
    //            em.close();
    //        }

            /* EntityManager Operations
                persist() - insert
                find() - select where id = ?
                merge() - update
                remove() - delete
                createQuery() - JPQL -> Inserting Query
             */

            // Insert / persist()
        try {

            // Begin Transaction
            /*tx.begin();
            //Inserting data
            em.persist(new User("Abdi Putar Balik", "apbal@mail.com"));
            // Commit Transaction
            tx.commit();
*/
        } catch (Exception e) {
            if(tx.isActive()) tx.rollback();
            System.err.println(e.getMessage());
        } finally {
            JPAConfig.disconnect();
        }

        try(EntityManager db = JPAConfig.connect()) {
            System.out.println("=== LIST ===");
            List<User> users = db.createQuery("SELECT u FROM User u", User.class).getResultList();
            users.forEach(System.out::println);

            System.out.println("=== FIND ===");
            User u = db.find(User.class, 8);
            System.out.println(u);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
