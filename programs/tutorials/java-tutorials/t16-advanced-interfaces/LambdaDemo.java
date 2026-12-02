import java.util.function.Function;

// Functional interfaces: exactly ONE abstract method -> can be written as a lambda
@FunctionalInterface
interface Discount {
    double apply(double price);

    static Discount none() {
        return price -> price;
    }
}

public class LambdaDemo {
    public static void main(String[] args) {
        Discount student = price -> price * 0.90;      // 10% off
        Discount festival = price -> price - 750;       // Rs 750 off

        Discount[] offers = { Discount.none(), student, festival };
        String[] labels = { "No discount", "Student 10%", "Festival -750" };
        for (int i = 0; i < offers.length; i++) {
            System.out.println(labels[i] + " : Rs " + offers[i].apply(5000));
        }

        Function<String, Integer> length = String::length;   // method reference
        System.out.println("Length of \"Cosmos\" = " + length.apply("Cosmos"));
    }
}
