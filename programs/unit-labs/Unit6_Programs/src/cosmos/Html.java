package cosmos;

// Reusable helpers for building HTML safely
public final class Html {
    private Html() { }

    // escape user text before writing it into HTML (stops XSS)
    public static String esc(Object o) {
        if (o == null) return "";
        return o.toString().replace("&", "&amp;")
                .replace("<", "&lt;").replace(">", "&gt;")
                .replace("\"", "&quot;").replace("'", "&#39;");
    }

    // a complete page with the shared style sheet
    public static String page(String title, String body) {
        return "<!DOCTYPE html><html><head><meta charset='UTF-8'>"
             + "<title>" + esc(title) + "</title>"
             + "<link rel='stylesheet' href='style.css'></head>"
             + "<body><h1>" + esc(title) + "</h1>" + body
             + "</body></html>";
    }
}
