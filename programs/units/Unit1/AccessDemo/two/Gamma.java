package two;

import one.Alpha;
import one.Beta;

public class Gamma {                       // other package, NOT related
    public static void main(String[] args) {
        Alpha x = new Alpha();
        x.showAll();
        new Beta().show();
        new AlphaSub().show();
        System.out.println("Gamma    sees a       = " + x.a);
        // x.b, x.c, x.d -> compile errors from here
    }
}
