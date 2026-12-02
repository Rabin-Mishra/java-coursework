// ABSTRACTION + ENCAPSULATION: common state and rules for every item in the library
public abstract class LibraryItem {
    private final String id;                 // private: changed only through methods
    private final String title;
    private boolean issued;

    protected LibraryItem(String id, String title) {
        this.id = id;
        this.title = title;
    }

    // each subclass decides these (POLYMORPHISM)
    public abstract int maxDays();
    public abstract double finePerDay();
    public abstract String type();

    public boolean canBeIssued() {           // overridden by Thesis
        return true;
    }

    // shared behaviour, written once
    public double fineFor(int daysKept) {
        int late = Math.max(0, daysKept - maxDays());
        return late * finePerDay();
    }

    void markIssued(boolean value) {         // package-private: only Library may call it
        issued = value;
    }

    public String getId()       { return id; }
    public String getTitle()    { return title; }
    public boolean isIssued()   { return issued; }

    @Override
    public String toString() {
        return String.format("%-4s %-9s %-28s %s", id, type(), title,
                issued ? "ISSUED" : "available");
    }
}
