package com.mlops;

import org.glassfish.grizzly.http.server.HttpServer;
import org.glassfish.jersey.grizzly2.httpserver.GrizzlyHttpServerFactory;

import java.net.URI;

/**
 * Application entry point.
 * Starts an embedded Grizzly HTTP server serving the JAX-RS API.
 */
public class Main {

    // ----------------------------------------------------------------
    // Constants
    // ----------------------------------------------------------------

    public static final String BASE_URI = "http://localhost:8080/";

    // ----------------------------------------------------------------
    // Server Startup
    // ----------------------------------------------------------------

    public static void main(String[] args) {
        final HttpServer server = GrizzlyHttpServerFactory.createHttpServer(
                URI.create(BASE_URI),
                new ApiApplication()
        );

        System.out.println("Server running at : " + BASE_URI + "api/v1");
        System.out.println("Press Ctrl+C to stop.");

        // Keep the server alive until the process is killed
        try {
            Thread.currentThread().join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Server interrupted, shutting down.");
            server.shutdownNow();
        }
    }

}