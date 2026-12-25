package com.filics;

import com.filics.server.GameHttpServer;

import java.io.IOException;

public class Main {
    static void main() throws IOException {

        GameHttpServer server = new GameHttpServer(8080);

        server.start();
    }
}
