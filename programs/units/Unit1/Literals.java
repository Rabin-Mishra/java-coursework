public class Literals {
    public static void main(String[] args) {
        int dec = 26;          // decimal
        int bin = 0b11010;     // binary  (0b prefix, Java 7)
        int oct = 032;         // octal   (leading 0)
        int hex = 0x1A;        // hexadecimal (0x prefix)
        System.out.println(dec + " " + bin + " " + oct + " " + hex);

        char c1 = 'J', c2 = 74, c3 = 'J';   // all the letter J
        System.out.println(c1 + "" + c2 + c3);
        System.out.println("Tab:\tNew line follows\nQuote: \"Java\"  Backslash: \\");
        double sci = 1.5e3;    // scientific notation = 1500.0
        System.out.println(sci);
    }
}
