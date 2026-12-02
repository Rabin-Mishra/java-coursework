import java.util.ArrayList;
import java.util.Collections;

public class ArrayListDemo {
    public static void main(String[] args) {
        ArrayList<String> cars = new ArrayList<String>();
        cars.add("Volvo");                  // add at end
        cars.add("BMW");
        cars.add("Ford");
        cars.add("Mazda");
        cars.add(1, "Tata");                // add at index 1
        System.out.println(cars);
        System.out.println("get(0)   = " + cars.get(0));
        cars.set(0, "Opel");                // replace
        cars.remove(2);                     // remove by index ("BMW")
        cars.remove("Ford");                // remove by value
        System.out.println(cars + " size=" + cars.size());
        System.out.println("contains Mazda? " + cars.contains("Mazda")
                           + ", indexOf Mazda = " + cars.indexOf("Mazda"));

        cars.add("Audi"); cars.add("Opel"); // duplicates allowed
        Collections.sort(cars);
        for (String c : cars) System.out.print(c + " ");
        System.out.println();
        for (int i = 0; i < cars.size(); i++) System.out.print(i + ":" + cars.get(i) + " ");
        System.out.println();
        cars.clear();
        System.out.println("after clear: " + cars + " isEmpty=" + cars.isEmpty());
    }
}
