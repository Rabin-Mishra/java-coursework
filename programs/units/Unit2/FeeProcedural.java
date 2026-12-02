// Procedural style: data and functions are separate
public class FeeProcedural {
    static String[] names = {"Aarav", "Sita"};     // data kept in global arrays
    static int[] credits  = {18, 21};

    static double calculateFee(int i) {            // function receives an index
        return credits[i] * 2500.0;
    }
    static void printReceipt(int i) {
        System.out.println(names[i] + " pays Rs. " + calculateFee(i));
    }
    public static void main(String[] args) {
        for (int i = 0; i < names.length; i++) printReceipt(i);
        credits[0] = -5;                           // any code can corrupt the data!
        printReceipt(0);
    }
}
