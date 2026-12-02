// Tutorial 1: verify that the JDK is installed and working
public class CheckSetup {
    public static void main(String[] args) {
        System.out.println("Java version : " + System.getProperty("java.version"));
        System.out.println("Java vendor  : " + System.getProperty("java.vendor"));
        System.out.println("Java home    : " + System.getProperty("java.home"));
        System.out.println("OS           : " + System.getProperty("os.name"));
        System.out.println("CPU cores    : " + Runtime.getRuntime().availableProcessors());
        System.out.println("Setup OK - you are ready to write Java!");
    }
}
