public class Magazine extends LibraryItem {
    public Magazine(String id, String title) {
        super(id, title);
    }

    @Override public int maxDays()       { return 7; }
    @Override public double finePerDay() { return 2.0; }
    @Override public String type()       { return "Magazine"; }
}
