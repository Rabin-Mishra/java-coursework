// switch statement and switch expression
public class DaySchedule {
    public static void main(String[] args) {
        String day = args.length > 0 ? args[0].toUpperCase() : "FRI";

        // 1. classic switch statement: remember break!
        switch (day) {
            case "SAT":
                System.out.println(day + ": holiday");
                break;
            case "FRI":
                System.out.println(day + ": short working day");
                break;
            default:
                System.out.println(day + ": full working day");
        }

        // 2. switch expression (Java 14+): no break, returns a value
        int classHours = switch (day) {
            case "SAT" -> 0;
            case "FRI" -> 4;
            case "SUN", "MON", "TUE", "WED", "THU" -> 6;   // several labels
            default -> -1;                                // unknown day
        };
        System.out.println("Class hours: " + classHours);
    }
}
