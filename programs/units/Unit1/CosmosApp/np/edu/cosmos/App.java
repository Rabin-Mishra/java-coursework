// File: np/edu/cosmos/App.java
package np.edu.cosmos;

import np.edu.cosmos.model.Student;     // class from another package
import static java.lang.Math.max;       // static import: use max() directly
import java.util.*;                     // all classes of java.util (not sub-packages)

public class App {
    public static void main(String[] args) {
        Student s = new Student("Sita");
        List<String> list = new ArrayList<>();
        list.add(s.getName());
        System.out.println("Student: " + list);
        System.out.println("max(45, 82) = " + max(45, 82));
        System.out.println("Fully qualified name: " + s.getClass().getName());
    }
}
