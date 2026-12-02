package tut;

// Escape text before writing it into HTML (prevents XSS)
public final class Html {
    private Html() { }

    public static String esc(Object value) {
        if (value == null) return "";
        return value.toString().replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;");
    }
}
