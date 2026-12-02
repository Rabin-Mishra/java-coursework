import java.io.*;
import java.net.*;

public class URLConnectionDemo {
    public static void main(String[] args) throws Exception {
        URL url = URI.create("https://example.com/").toURL();
        URLConnection con = url.openConnection();   // 1. open
        con.setConnectTimeout(5000);  // 2. configure
        con.connect();  // 3. connect

        HttpURLConnection http = (HttpURLConnection) con;
        System.out.println("Status : " + http.getResponseCode());
        System.out.println("Type   : " + con.getContentType());
        System.out.println("Server : " + con.getHeaderField("Server"));

        try (var br = new BufferedReader(  // 4. read body
                new InputStreamReader(con.getInputStream()))) {
            br.lines().limit(5).forEach(System.out::println);
        }
        http.disconnect();
    }
}
