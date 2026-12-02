import com.sun.net.httpserver.*;
import java.io.*;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

// A tiny web server (JDK built-in) so URL programs can be tested offline on localhost:8080
public class MiniWebServer {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", ex -> {
            String html = "<!doctype html>\n<html>\n<head><title>Cosmos College</title></head>\n"
                        + "<body><h1>Unit 4 - Networking</h1>\n<p>Served by MiniWebServer</p>\n</body>\n</html>\n";
            send(ex, 200, "text/html; charset=UTF-8", html);
        });
        server.createContext("/register", ex -> {              // handles an HTML-form POST
            String body = new String(ex.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
            System.out.println(ex.getRequestMethod() + " /register  body=" + body);
            send(ex, 201, "text/plain", "Registered: " + body);
        });
        server.start();
        System.out.println("Web server running at http://localhost:8080/");
    }
    static void send(HttpExchange ex, int code, String type, String text) throws IOException {
        byte[] b = text.getBytes(StandardCharsets.UTF_8);
        ex.getResponseHeaders().set("Content-Type", type);
        ex.getResponseHeaders().set("Server", "MiniWebServer/1.0");
        ex.sendResponseHeaders(code, b.length);
        try (OutputStream os = ex.getResponseBody()) { os.write(b); }
        if (!ex.getRequestMethod().equals("POST"))
            System.out.println(ex.getRequestMethod() + " " + ex.getRequestURI() + " -> " + code);
    }
}
