interface Readable  { String read(); }
interface Writable  { void write(String s); }
interface ReadWrite extends Readable, Writable {     // interface extends MANY interfaces
    default void copyTo(Writable target) { target.write(read()); }
}

class Notebook implements ReadWrite {
    private final StringBuilder text = new StringBuilder();
    public String read() { return text.toString(); }
    public void write(String s) { text.append(s); }
}

public class InterfaceExtends {
    public static void main(String[] args) {
        Notebook a = new Notebook(), b = new Notebook();
        a.write("Unit 2 notes");
        a.copyTo(b);
        System.out.println("b contains: " + b.read());
        System.out.println(b instanceof Readable && b instanceof Writable);
    }
}
