public class SwitchExpression {
    enum Level { BACHELOR, MASTER }

    public static void main(String[] args) {
        // 1. Arrow form: returns a value, no fall-through, no break
        String grade = "B+";
        double point = switch (grade) {
            case "A"       -> 4.0;
            case "A-"      -> 3.7;
            case "B+"      -> 3.3;
            case "B"       -> 3.0;
            case "C+", "C" -> 2.5;          // several labels in one case
            default        -> 0.0;
        };                                   // note the semicolon
        System.out.println(grade + " = " + point + " grade points");

        // 2. Block form with yield
        Level level = Level.BACHELOR;
        int labFee = 15_000;
        int fee = switch (level) {
            case BACHELOR -> {
                int base = 120_000;
                yield base + labFee;         // yield gives the value of the block
            }
            case MASTER -> 180_000;
        };                                   // all enum constants covered: no default needed
        System.out.println(level + " fee = Rs. " + fee);

        // 3. Arrow form as a statement
        String day = "SAT";
        switch (day) {
            case "SAT"        -> System.out.println("Weekend in Nepal");
            case "SUN", "MON" -> System.out.println("Week starts");
            default           -> System.out.println("Working day");
        }

        // 4. Pattern matching switch (Java 21)
        Object o = 42;
        String desc = switch (o) {
            case Integer i when i > 40 -> "big integer " + i;
            case Integer i             -> "integer " + i;
            case String s              -> "string of length " + s.length();
            default                    -> "something else";
        };
        System.out.println(desc);
    }
}
