package SingletonPatternExample;

public class SingletonTest {
    public static void main(String[] args) {
        System.out.println("=== Testing Singleton Pattern ===");

        // Retrieve two instances of Logger
        Logger logger1 = Logger.getInstance();
        Logger logger2 = Logger.getInstance();

        // Log messages using both instances
        logger1.log("This is the first log message from logger1.");
        logger2.log("This is the second log message from logger2.");

        // Check if both instances refer to the same memory address
        System.out.println("Logger 1 HashCode: " + logger1.hashCode());
        System.out.println("Logger 2 HashCode: " + logger2.hashCode());

        if (logger1 == logger2) {
            System.out.println("SUCCESS: Both logger1 and logger2 point to the exact same instance.");
        } else {
            System.out.println("FAILURE: logger1 and logger2 point to different instances.");
        }
    }
}
