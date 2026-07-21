package singleton;

public class Logger {

    // Static variable to hold the single instance
    private static Logger instance;

    // Private constructor
    private Logger() {
        System.out.println("Logger Instance Created");
    }

    // Static method to return the same object
    public static Logger getInstance() {

        if (instance == null) {
            instance = new Logger();
        }

        return instance;
    }

    // Method to print log messages
    public void log(String message) {
        System.out.println("[LOG] " + message);
    }
}