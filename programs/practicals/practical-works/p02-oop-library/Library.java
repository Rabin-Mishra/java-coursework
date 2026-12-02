import java.util.LinkedHashMap;
import java.util.Map;

// The library works only with LibraryItem references: new item types need NO changes here
public class Library {
    private final Map<String, LibraryItem> items = new LinkedHashMap<>();
    private final Map<String, Member> members = new LinkedHashMap<>();

    public void addItem(LibraryItem item) { items.put(item.getId(), item); }
    public void addMember(Member m)       { members.put(m.getId(), m); }

    public void issue(String memberId, String itemId) throws LibraryException {
        Member m = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (!item.canBeIssued()) {
            throw new LibraryException(item.getTitle() + " is reference only");
        }
        if (item.isIssued()) {
            throw new LibraryException(item.getTitle() + " is already issued");
        }
        if (m.getBorrowed().size() >= Member.LIMIT) {
            throw new LibraryException(m.getName() + " already has " + Member.LIMIT + " items");
        }
        item.markIssued(true);
        m.borrow(item);
        System.out.println("Issued   : " + item.getTitle() + " -> " + m.getName());
    }

    public double giveBack(String memberId, String itemId, int daysKept) throws LibraryException {
        Member m = findMember(memberId);
        LibraryItem item = findItem(itemId);
        if (!m.getBorrowed().contains(item)) {
            throw new LibraryException(m.getName() + " did not borrow " + item.getTitle());
        }
        item.markIssued(false);
        m.giveBack(item);
        double fine = item.fineFor(daysKept);                 // polymorphic call
        System.out.printf("Returned : %s after %d days, fine Rs %.2f%n",
                item.getTitle(), daysKept, fine);
        return fine;
    }

    public void printCatalogue() {
        System.out.println("---- Catalogue ----");
        for (LibraryItem item : items.values()) {
            System.out.println(item);                         // calls toString()
        }
    }

    private Member findMember(String id) throws LibraryException {
        Member m = members.get(id);
        if (m == null) throw new LibraryException("No member " + id);
        return m;
    }

    private LibraryItem findItem(String id) throws LibraryException {
        LibraryItem item = items.get(id);
        if (item == null) throw new LibraryException("No item " + id);
        return item;
    }
}
