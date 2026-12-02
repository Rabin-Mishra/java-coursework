// w3schools style: create a class and objects
public class ClassObject {
    int x = 5;                                   // attribute (field)

    public static void main(String[] args) {
        ClassObject myObj1 = new ClassObject();  // object 1
        ClassObject myObj2 = new ClassObject();  // object 2
        myObj2.x = 25;                           // change only object 2
        System.out.println(myObj1.x);
        System.out.println(myObj2.x);
    }
}
