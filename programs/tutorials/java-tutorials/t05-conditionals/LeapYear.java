// Logical operators: && (AND), || (OR), ! (NOT)
public class LeapYear {
    public static void main(String[] args) {
        int[] years = {1900, 2000, 2024, 2026};

        for (int year : years) {
            // leap: divisible by 4 AND not by 100, OR divisible by 400
            boolean leap = (year % 4 == 0 && year % 100 != 0) || year % 400 == 0;
            System.out.println(year + (leap ? " is a leap year" : " is NOT a leap year"));
        }

        boolean holiday = false;
        if (!holiday) {
            System.out.println("Go to college today!");
        }
    }
}
