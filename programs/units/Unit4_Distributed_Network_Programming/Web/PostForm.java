import java.io.*;
import java.net.*;
import java.nio.charset.StandardCharsets;

// URLConnection can WRITE: send an HTML-form POST (URL alone cannot)
public class PostForm {
    public static void main(String[] args) throws Exception {
        URL url = URI.create("http://localhost:8080/register").toURL();
        HttpURLConnection con = (HttpURLConnection) url.openConnection();
        con.setRequestMethod("POST");
        con.setDoOutput(true);                                       // we will write a body
        con.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
        String form = "name=" + URLEncoder.encode("Anisha Gurung", StandardCharsets.UTF_8) + "&unit=4";
        try (OutputStream os = con.getOutputStream()) {
            os.write(form.getBytes(StandardCharsets.UTF_8));
        }
        System.out.println("Sent    : " + form);
        System.out.println("Status  : " + con.getResponseCode() + " " + con.getResponseMessage());
        try (var in = new BufferedReader(new InputStreamReader(con.getInputStream()))) {
            System.out.println("Reply   : " + in.readLine());
        }
    }
}
