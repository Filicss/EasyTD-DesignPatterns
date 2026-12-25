package com.filics.server;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.filics.game.map.GameMap;
import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class GameHttpServer {

    private final int port;
    private final ObjectMapper objectMapper;

    public GameHttpServer(int port) {
        this.port = port;
        objectMapper = new ObjectMapper();
    }

    /**
     * Starts server
     * @throws IOException
     */
    public void start() throws IOException {


        // Create HTTP Server
        HttpServer server = HttpServer.create(new InetSocketAddress("127.0.0.1", port), 0);

        // Register a request handler that gets static resources.
        server.createContext("/", this::handleStaticResource);

        // Register a request handler "/api/game/map"
        server.createContext("/api/game/gameMap", exchange -> {
            try {
                // Prepare response content
                GameMap gameMap = new GameMap();

                // Serialize GameMap into JSON
                String json = objectMapper.writeValueAsString(gameMap);

                sendResponse(exchange,
                        json.getBytes(java.nio.charset.StandardCharsets.UTF_8),
                        "application/json; charset=UTF-8");

            } catch (Exception e) {
                System.err.println("Error in /api/game/map");
                e.printStackTrace();
            }
        });

        // Start server
        server.start();

        System.out.println("Server started: http://localhost:" + port);
    }

    private void handleStaticResource(HttpExchange exchange) throws IOException {
        String path = exchange.getRequestURI().getPath();

        // Map the root path to index.html
        if (path.equals("/")) {
            path = "/index.html";
        }

        // 1. Load the HTML file from classpath
        try (InputStream inputStream = getClass().getResourceAsStream("/web" + path)) {

            if (inputStream == null) {
                byte[] message = "404 - Not Found".getBytes(StandardCharsets.UTF_8);
                sendResponse(exchange, message, "text/html; charset=UTF-8", 404);
            }

            byte[] content = inputStream.readAllBytes();

            String contentType = getContentType(path);

            sendResponse(exchange, content, contentType);
        }
    }

    private String getContentType(String path) {

        // Get the content type so it can automatically be added to request header
        if (path.endsWith(".html")) {
            return "text/html; charset=UTF-8";
        }

        if (path.endsWith(".css")) {
            return "text/css; charset=UTF-8";
        }

        if (path.endsWith(".js")) {
            return "text/javascript; charset=UTF-8";
        }

        return "application/octet-stream";
    }

    private void sendResponse(HttpExchange exchange, byte[] content, String contentType) throws IOException {
        sendResponse(exchange, content, contentType, 200);
    }

    /**
     * Send a response
     * @param exchange the exchange from a request
     * @param content the response content
     * @param contentType the typ of content
     * @param statusCode the status code
     * @throws IOException
     */
    private void sendResponse(HttpExchange exchange, byte[] content, String contentType, int statusCode) throws IOException {
        // 1. Set the response header
        exchange.getResponseHeaders().set("Content-Type", contentType);

        // 2. Send the status code and response header
        exchange.sendResponseHeaders(statusCode, content.length);

        try (OutputStream outputStream = exchange.getResponseBody()) {
            // 3. Write the request context in the response body
            outputStream.write(content);
        }
    }
}
