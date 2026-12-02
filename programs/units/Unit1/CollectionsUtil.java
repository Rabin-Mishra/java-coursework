import java.util.*;

public class CollectionsUtil {
    public static void main(String[] args) {
        List<Integer> marks = new ArrayList<>(List.of(67, 89, 45, 92, 78, 89));
        Collections.sort(marks);
        System.out.println("sort        : " + marks);
        System.out.println("max / min   : " + Collections.max(marks) + " / "
                           + Collections.min(marks));
        System.out.println("frequency 89: " + Collections.frequency(marks, 89));
        System.out.println("binarySearch(78) index = " + Collections.binarySearch(marks, 78));
        Collections.reverse(marks);
        System.out.println("reverse     : " + marks);
        Collections.swap(marks, 0, marks.size() - 1);
        System.out.println("swap ends   : " + marks);
        Collections.shuffle(marks, new Random(7));
        System.out.println("shuffle     : " + marks);
        marks.sort(Comparator.reverseOrder());
        System.out.println("descending  : " + marks);

        int[] arr = {5, 3, 9, 1};
        Arrays.sort(arr);                                   // Arrays class for arrays
        System.out.println("Arrays.sort : " + Arrays.toString(arr));
        List<String> fixed = Arrays.asList("IT", "CE", "SE");
        System.out.println("asList      : " + fixed);

        List<String> ro = List.of("IT", "CE");              // Java 9: immutable
        try { ro.add("SE"); }
        catch (UnsupportedOperationException e) {
            System.out.println("List.of is immutable -> UnsupportedOperationException");
        }
        List<String> copy = new ArrayList<>(ro); copy.add("SE");
        System.out.println("mutable copy: " + copy);
    }
}
