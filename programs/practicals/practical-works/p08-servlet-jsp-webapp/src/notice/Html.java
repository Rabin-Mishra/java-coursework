package notice;

// Escape user text before writing it into a page (stops XSS)
public final class Html {
    private Html() { }

    public static String esc(Object v) {
        if (v == null) return "";
        return v.toString().replace("&", "&amp;").replace("<", "&lt;")
                .replace(">", "&gt;").replace("\"", "&quot;").replace("'", "&#39;");
    }
}
