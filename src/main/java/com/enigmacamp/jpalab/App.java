package com.enigmacamp.jpalab;

import com.enigmacamp.jpalab.config.JPAConfig;
import com.enigmacamp.jpalab.dao.StudentDAO;
import com.enigmacamp.jpalab.delivery.Server;
import com.enigmacamp.jpalab.delivery.controller.StudentController;
import com.enigmacamp.jpalab.model.Skill;
import com.enigmacamp.jpalab.model.Student;
import com.enigmacamp.jpalab.model.StudentProfile;
import com.enigmacamp.jpalab.service.StudentService;
import jakarta.persistence.EntityManager;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Slf4j
public class App {

    private static final Logger LOGGER = LoggerFactory.getLogger(App.class);

    public static void main(String[] args) {
        LOGGER.info("Starting Application...");

        Server newServer = Server.start();
        newServer.run();

        LOGGER.info("Application Ended");
    }

}
