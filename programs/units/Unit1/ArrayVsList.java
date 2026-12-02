import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ArrayVsList {
    public static void main(String[] args) {
        String[] names = new String[3];          // array: size fixed at creation
        names[0] = "Hari"; names[1] = "Gita"; names[2] = "Ram";
        try {
            names[3] = "Sita";                   // no room!
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Array is full: " + e.getMessage());
        }

        List<String> list = new ArrayList<>();   // collection: grows as needed
        list.add("Hari"); list.add("Gita"); list.add("Ram"); list.add("Sita");
        Collections.sort(list);                  // ready-made algorithm
        System.out.println("List: " + list + ", size = " + list.size());
    }
}
