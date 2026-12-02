import java.io.*;
import java.net.*;

// URL processing with only the URL class: parse it, then openStream() to read the body
public class URLReader {
    public static void main(String[] args) throws Exception {
        URL url = URI.create(args.length > 0 ? args[0] : "https://example.com/").toURL();
        System.out.println("Reading " + url.getProtocol() + "://" + url.getHost() + ":" + url.getPort() + url.getPath());
        try (BufferedReader in = new BufferedReader(new InputStreamReader(url.openStream()))) {
            String line;
            int n = 0;
            while ((line = in.readLine()) != null)
                System.out.println(++n + ": " + line);
        }
    }
}
