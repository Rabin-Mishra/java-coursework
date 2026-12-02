package two;

import one.Alpha;

public class AlphaSub extends Alpha {      // other package, but a subclass
    public void show() {
        System.out.println("AlphaSub sees a b     = " + a + " " + b);  // b via inheritance
        // c -> ERROR: c is not public in Alpha; cannot be accessed from outside package
        // d -> ERROR: d has private access in Alpha
    }
}
