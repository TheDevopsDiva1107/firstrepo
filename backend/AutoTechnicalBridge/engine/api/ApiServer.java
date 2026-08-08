package engine.api;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import engine.EngineHolder;

public class ApiServer {

    public static void main(String[] args)
            throws Exception {

        HttpServer server =
                HttpServer.create(
                        new InetSocketAddress(9999),
                        0);

        server.createContext(
                "/start",
                ApiServer::handleStart);

        server.createContext(
                "/message",
                ApiServer::handleMessage);

        server.start();

        System.out.println(
                "Server Started On Port 9999");
    }

    private static void handleStart(
            HttpExchange exchange)
            throws IOException {

        try {

            String response =
                    EngineHolder.engine
                            .getNextMessage();

            exchange.sendResponseHeaders(
                    200,
                    response.length());

            OutputStream os =
                    exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    private static void handleMessage(
            HttpExchange exchange)
            throws IOException {

        try {

            String body =
                    new String(
                            exchange
                                    .getRequestBody()
                                    .readAllBytes());

            EngineHolder.engine
                    .receiveMessage(body);

            String response =
                    EngineHolder.engine
                            .getNextMessage();

            exchange.sendResponseHeaders(
                    200,
                    response.length());

            OutputStream os =
                    exchange.getResponseBody();

            os.write(response.getBytes());

            os.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}