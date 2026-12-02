public class SwitchClassic {
    public static void main(String[] args) {
        // w3schools style: day of the week
        int day = 4;
        switch (day) {
            case 1:  System.out.println("Sunday");    break;
            case 2:  System.out.println("Monday");    break;
            case 3:  System.out.println("Tuesday");   break;
            case 4:  System.out.println("Wednesday"); break;
            case 5:  System.out.println("Thursday");  break;
            case 6:  System.out.println("Friday");    break;
            case 7:  System.out.println("Saturday");  break;
            default: System.out.println("Invalid day");
        }

        // String switch + grouping cases with fall-through
        String faculty = "IT";
        int semesters;
        switch (faculty) {
            case "Computer":
            case "IT":
            case "Software":
                semesters = 8;
                break;          // without break, execution falls into next case
            case "Diploma":
                semesters = 6;
                break;
            default:
                semesters = 0;
        }
        System.out.println(faculty + " has " + semesters + " semesters");

        // What happens when break is forgotten?
        int x = 2;
        switch (x) {
            case 1: System.out.println("one");
            case 2: System.out.println("two");
            case 3: System.out.println("three");
            default: System.out.println("default");
        }
    }
}
