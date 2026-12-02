public class StringBasics {
    public static void main(String[] args) {
        String s1 = "Cosmos";                 // string literal (String pool)
        String s2 = "Cosmos";                 // same pooled object
        String s3 = new String("Cosmos");     // new object on the heap

        System.out.println(s1 == s2);         // compares references
        System.out.println(s1 == s3);
        System.out.println(s1.equals(s3));    // compares content -> use this!

        String txt = "Advanced Java";
        System.out.println(txt.length() + " " + txt.toUpperCase() + " " + txt.charAt(0));
        System.out.println(txt.indexOf("Java") + " " + txt.substring(9) + " "
                           + txt.contains("Java"));
        System.out.println(txt.replace('a', '@') + " | " + "  trim me  ".trim() + "|");

        String t = "Hi";
        t.concat(" there");                   // Strings are IMMUTABLE: result thrown away
        System.out.println(t);
        t = t.concat(" there");               // keep the new String
        System.out.println(t);

        StringBuilder sb = new StringBuilder("Java");   // mutable alternative
        sb.append(" 21").reverse();
        System.out.println(sb);
    }
}
