package com.enigmacamp.jpalab;

import com.enigmacamp.jpalab.delivery.Server;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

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
