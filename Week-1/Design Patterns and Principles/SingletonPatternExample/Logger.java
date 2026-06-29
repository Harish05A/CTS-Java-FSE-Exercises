package SingletonPatternExample;

public class Logger {
    // Private static instance of the same class
    private static volatile Logger instance;

    // Private constructor to prevent instantiation from other classes
    private Logger() {
        // Prevent instantiation via reflection
        if (instance != null) {
            throw new IllegalStateException("Already initialized");
        }
    }

    // Public static method to provide the global point of access
    public static Logger getInstance() {
        if (instance == null) { // First check
            synchronized (Logger.class) {
                if (instance == null) { // Double check
                    instance = new Logger();
                }
            }
        }
        return instance;
    }

    // Example log method
    public void log(String message) {
        System.out.println("[LOG] " + System.currentTimeMillis() + ": " + message);
    }
}
