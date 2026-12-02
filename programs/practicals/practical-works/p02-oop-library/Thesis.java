// A reference-only item: it overrides the rule that items can be issued
public class Thesis extends LibraryItem {
    public Thesis(String id, String title) {
        super(id, title);
    }

    @Override public int maxDays()        { return 0; }
    @Override public double finePerDay()  { return 0; }
    @Override public String type()        { return "Thesis"; }
    @Override public boolean canBeIssued() { return false; }
}
