import java.net.URI;
import java.net.http.*;

// Java 11+ modern alternative to HttpURLConnection
public class HttpClientDemo {
    public static void main(String[] args) throws Exception {
        var client = HttpClient.newHttpClient();
        var req = HttpRequest.newBuilder(
                URI.create(args.length > 0 ? args[0] : "https://example.com")).build();
        HttpResponse<String> res = client.send(req,
                HttpResponse.BodyHandlers.ofString());
        System.out.println("Status : " + res.statusCode());
        System.out.println("Header : " + res.headers().firstValue("content-type").orElse("?"));
        System.out.println("Body   : " + res.body().lines().skip(2).findFirst().orElse(""));
    }
}
