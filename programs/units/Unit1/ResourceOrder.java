public class ResourceOrder {
    static class Res implements AutoCloseable {           // any AutoCloseable works
        private final String name;
        Res(String name) { this.name = name; System.out.println("open  " + name); }
        public void close() { System.out.println("close " + name); }
    }
    public static void main(String[] args) {
        try (Res a = new Res("database"); Res b = new Res("file")) {
            System.out.println("working...");
            throw new IllegalStateException("boom");
        } catch (IllegalStateException e) {
            System.out.println("caught " + e.getMessage() + " (after both closed)");
        }
    }
}
