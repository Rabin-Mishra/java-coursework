import java.util.Objects;

class Book {
    private final String isbn, title;
    Book(String isbn, String title) { this.isbn = isbn; this.title = title; }

    @Override
    public String toString() {                       // inherited from Object, overridden
        return "Book[" + isbn + ", " + title + "]";
    }
    @Override
    public boolean equals(Object o) {                // equal if same ISBN
        if (this == o) return true;
        if (!(o instanceof Book b)) return false;
        return isbn.equals(b.isbn);
    }
    @Override
    public int hashCode() { return Objects.hash(isbn); }
}

class Pen { }                                         // uses Object's versions

public class ObjectMethods {
    public static void main(String[] args) {
        Book b1 = new Book("978-1", "Core Java");
        Book b2 = new Book("978-1", "Core Java");
        System.out.println(b1);                       // calls toString()
        System.out.println("b1 == b2      : " + (b1 == b2));
        System.out.println("b1.equals(b2) : " + b1.equals(b2));
        System.out.println("same hashCode : " + (b1.hashCode() == b2.hashCode()));
        System.out.println("getClass()    : " + b1.getClass().getName());

        Pen p = new Pen();
        System.out.println("Pen toString starts with: " + p.toString().split("@")[0] + "@...");
        System.out.println("Pen equals new Pen? " + p.equals(new Pen()));
    }
}
