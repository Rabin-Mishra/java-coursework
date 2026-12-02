class Book {
    String title;      // no constructor written -> compiler adds Book() { super(); }
    int pages;
    boolean issued;
    char grade;
    double price;
}

public class DefaultConstructor {
    public static void main(String[] args) {
        Book b = new Book();
        System.out.println("title=" + b.title + ", pages=" + b.pages + ", issued=" + b.issued
                           + ", grade=[" + b.grade + "], price=" + b.price);
    }
}
