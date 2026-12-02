public class TryCatchBasic {
    public static void main(String[] args) {
        try {
            int[] myNumbers = {1, 2, 3};
            System.out.println(myNumbers[10]);           // index 10 does not exist
        } catch (Exception e) {
            System.out.println("Something went wrong.");
            System.out.println("getMessage(): " + e.getMessage());
            System.out.println("toString()  : " + e);
        }
        System.out.println("Program continues normally...");
    }
}
