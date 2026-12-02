// Practical 2: Library Management System (OOP demo)
public class LibraryApp {
    public static void main(String[] args) {
        Library lib = new Library();
        lib.addItem(new Book("B1", "Head First Java", "Sierra"));
        lib.addItem(new Book("B2", "Effective Java", "Bloch"));
        lib.addItem(new Magazine("M1", "PC World Nov 2026"));
        lib.addItem(new Thesis("T1", "Smart Irrigation in Kaski"));
        lib.addMember(new Member("S01", "Sita"));
        lib.addMember(new Member("S02", "Ram"));

        lib.printCatalogue();
        System.out.println();

        // each line is one request; rule violations are reported, not crashes
        String[][] issues = {{"S01", "B1"}, {"S01", "M1"}, {"S01", "B2"}, {"S02", "B1"},
                             {"S02", "T1"}, {"S03", "B2"}};
        for (String[] r : issues) {
            try {
                lib.issue(r[0], r[1]);
            } catch (LibraryException e) {
                System.out.println("Refused  : " + e.getMessage());
            }
        }

        System.out.println();
        double total = 0;
        try {
            total += lib.giveBack("S01", "B1", 10);              // on time
            total += lib.giveBack("S01", "M1", 12);              // 5 days late x Rs 2
            lib.issue("S02", "B1");
            total += lib.giveBack("S02", "B1", 20);              // 6 days late x Rs 5
        } catch (LibraryException e) {
            System.out.println("Refused  : " + e.getMessage());
        }
        System.out.printf("Total fines collected: Rs %.2f%n%n", total);
        lib.printCatalogue();
    }
}
