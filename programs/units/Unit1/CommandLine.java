public class CommandLine {
    public static void main(String[] args) {
        System.out.println("Number of arguments = " + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "] = " + args[i]);
        }
        int age = Integer.parseInt(args[1]);   // arguments are Strings -> convert
        System.out.println("Next year " + args[0] + " will be " + (age + 1));
    }
}
