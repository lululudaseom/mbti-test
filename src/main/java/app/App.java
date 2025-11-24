package app;

import com.sun.net.httpserver.HttpServer;
import controller.MbtiController;

import java.net.InetSocketAddress;

public class App {
    public static void main(String[] args) throws Exception {
        var server = HttpServer.create(new InetSocketAddress(8080), 0);

        // 정적 파일 제공
        server.createContext("/", exchange -> {
            var path = exchange.getRequestURI().getPath();
            var file = "src/main/resources/public" + (path.equals("/") ? "/index.html" : path);

            try {
                var bytes = java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(file));
                exchange.sendResponseHeaders(200, bytes.length);
                exchange.getResponseBody().write(bytes);
                exchange.close();
            } catch (Exception e) {
                var msg = "Not Found";
                exchange.sendResponseHeaders(404, msg.length());
                exchange.getResponseBody().write(msg.getBytes());
                exchange.close();
            }
        });

        // MBTI API
        server.createContext("/api/mbti", new MbtiController());

        System.out.println("http://localhost:8080 서버 시작됨");
        server.start();
    }
}
