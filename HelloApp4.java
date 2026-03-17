public class HelloApp4 {
    public static void main(String[] args) {
        // Check if any arguments were provided
        if (args.length == 0) {
            System.out.println("Hello, Guest!");
        } else {
            // Iterate through all provided arguments
            for (String name : args) {
                System.out.println("Hello, " + name + "!");
            }
        }
    }
}