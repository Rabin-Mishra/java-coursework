import java.util.Scanner;

public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a year: ");
        int year = sc.nextInt();
        boolean leap = (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
        if (leap)
            System.out.println(year + " is a leap year");
        else
            System.out.println(year + " is not a leap year");
        for (int y : new int[]{1900, 2000, 2026}) {
            boolean l = (y % 4 == 0 && y % 100 != 0) || y % 400 == 0;
            System.out.println(y + (l ? " leap" : " not leap"));
        }
    }
}
