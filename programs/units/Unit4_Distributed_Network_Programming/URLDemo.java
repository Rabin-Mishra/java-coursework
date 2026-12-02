import java.net.*;

public class URLDemo {
    public static void main(String[] args) throws Exception {
        URL url = URI.create(
            "https://www.example.com:8080/docs/java.html?unit=4#rmi")
            .toURL();  // Java 20+: prefer URI
        System.out.println("Protocol : " + url.getProtocol());
        System.out.println("Host     : " + url.getHost());
        System.out.println("Port     : " + url.getPort());
        System.out.println("Default  : " + url.getDefaultPort());
        System.out.println("Path     : " + url.getPath());
        System.out.println("Query    : " + url.getQuery());
        System.out.println("File     : " + url.getFile());
        System.out.println("Ref      : " + url.getRef());

        URL noPort = URI.create("http://pu.edu.np/notice").toURL();
        System.out.println("No port given -> getPort() = " + noPort.getPort()
                           + ", getDefaultPort() = " + noPort.getDefaultPort());
        try {
            URI.create("ht tp://bad url").toURL();         // space is illegal
        } catch (IllegalArgumentException e) {
            System.out.println("Bad URL -> " + e.getClass().getSimpleName());
        }
    }
}
