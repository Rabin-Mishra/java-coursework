import java.io.*;
import java.net.*;
import java.nio.file.*;
import java.util.Scanner;

// Lab 5: read a URL from the user, save the page to page.html
public class PageDownloader {
    public static void main(String[] args) throws Exception {
        System.out.print("Enter URL: ");
        String address = new Scanner(System.in).nextLine().trim();
        HttpURLConnection con = (HttpURLConnection) URI.create(address).toURL().openConnection();
        con.setConnectTimeout(5000);
        System.out.println("Status       : " + con.getResponseCode());
        System.out.println("Content type : " + con.getContentType());
        try (InputStream in = con.getInputStream()) {
            long bytes = Files.copy(in, Path.of("page.html"), StandardCopyOption.REPLACE_EXISTING);
            System.out.println("Saved " + bytes + " bytes to page.html");
        }
    }
}
