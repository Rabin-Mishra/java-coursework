public class Loops {
    public static void main(String[] args) {
        // 1. for loop: when the number of repetitions is known
        for (int i = 1; i <= 5; i++) {
            System.out.print(i + " ");
        }
        System.out.println();

        // 2. while loop: checks condition first
        int n = 1234, sum = 0;
        while (n > 0) {
            sum += n % 10;     // take last digit
            n /= 10;           // remove last digit
        }
        System.out.println("Sum of digits of 1234 = " + sum);

        // 3. do-while loop: runs at least once
        int k = 10;
        do {
            System.out.println("do-while ran once even though k = " + k);
        } while (k < 5);

        // 4. for-each loop: visit every element of an array
        String[] cars = {"Volvo", "BMW", "Ford", "Mazda"};
        for (String car : cars) {
            System.out.print(car + "  ");
        }
        System.out.println();

        // 5. break and continue
        for (int i = 1; i <= 10; i++) {
            if (i == 4) continue;   // skip 4
            if (i == 8) break;      // stop at 8
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
