package school;

public class Person {
    private   String pin  = "1234";     // class only
              String city = "Pokhara";  // package only (default)
    protected String name = "Sita";     // package + subclasses
    public    int    age  = 21;         // everyone

    public String getPinHint() { return pin.charAt(0) + "***"; }
}
