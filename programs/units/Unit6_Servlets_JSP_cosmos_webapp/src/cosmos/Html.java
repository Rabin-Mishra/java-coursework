package cosmos;

// Small helper used by every servlet in this unit
public final class Html {
    private Html() {}

    // escape text before putting it into HTML (prevents XSS)
    public static String esc(Object o) {
        if (o == null) return "";
        StringBuilder b = new StringBuilder();
        for (char ch : o.toString().toCharArray()) {
            switch (ch) {
                case '<'  -> b.append("&lt;");
                case '>'  -> b.append("&gt;");
                case '&'  -> b.append("&amp;");
                case '"'  -> b.append("&quot;");
                case '\'' -> b.append("&#39;");
                default   -> b.append(ch);
            }
        }
        return b.toString();
    }

    // wrap a body in a complete page that uses the shared style sheet
    public static String page(String title, String body) {
        return "<!DOCTYPE html><html><head><meta charset='UTF-8'><title>"
             + esc(title) + "</title><link rel='stylesheet' href='style.css'>"
             + "</head><body><h1>" + esc(title) + "</h1>" + body + "</body></html>";
    }
}
