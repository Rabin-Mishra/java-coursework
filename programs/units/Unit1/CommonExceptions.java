public class CommonExceptions {
    public static void main(String[] args) {
        // 1. ArithmeticException
        try { int x = 50 / 0; }
        catch (ArithmeticException e) { System.out.println("1. " + e); }

        // 2. NullPointerException
        try { String s = null; System.out.println(s.length()); }
        catch (NullPointerException e) { System.out.println("2. NullPointerException caught"); }

        // 3. ArrayIndexOutOfBoundsException
        try { int[] a = new int[5]; a[10] = 50; }
        catch (ArrayIndexOutOfBoundsException e) { System.out.println("3. " + e); }

        // 4. NumberFormatException
        try { int n = Integer.parseInt("abc"); }
        catch (NumberFormatException e) { System.out.println("4. " + e); }

        // 5. ClassCastException
        try { Object o = "text"; Integer i = (Integer) o; }
        catch (ClassCastException e) { System.out.println("5. ClassCastException caught"); }

        // 6. StringIndexOutOfBoundsException
        try { "Java".charAt(9); }
        catch (StringIndexOutOfBoundsException e) { System.out.println("6. " + e); }
    }
}
