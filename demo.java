public class HelloApp {
    public static void main(String[] args) {

        if (args.length == 0) {
            // No arguments provided - display default message
            System.out.println("Hello, World!");
        } else {
            // Build name string using Enhanced For Loop + StringBuilder
            StringBuilder nameBuilder = new StringBuilder();

            for (String name : args) {
                nameBuilder.append(name).append(", ");
            }

            // Remove trailing ", " using substring
            String names = nameBuilder.substring(0, nameBuilder.length() - 2);

            System.out.println("Hello, " + names + "!");
        }
    }
}
