interface Printable { void print(); }
interface Scannable { void scan();  }

class AllInOnePrinter implements Printable, Scannable {
    public void print() { System.out.println("Printing..."); }
    public void scan()  { System.out.println("Scanning..."); }
}

public class MultiInterfaceDemo {
    public static void main(String[] args) {
        AllInOnePrinter p = new AllInOnePrinter();
        p.print();
        p.scan();
        Printable pr = p;   // same object seen as Printable
        pr.print();
        Scannable sc = p;   // ... and as Scannable
        sc.scan();
    }
}
