/**
 * DatacenterConfig - Utility Class
 *
 * Provides configuration constants and standard operating procedures
 * for the data center. All members are static — no instantiation needed.
 */
public class DatacenterConfig {

    // A constant representing the default deployment region
    public static final String DEFAULT_REGION = "us-east-1";

    /**
     * Prints the Standard Operating Procedures for the data center.
     * Should be called before any node operations are performed.
     */
    public static void printSop() {
        System.out.println("========================================");
        System.out.println("       STANDARD OPERATING PROCEDURES    ");
        System.out.println("========================================");
        System.out.println("1. All nodes must be toggled ON before memory allocation.");
        System.out.println("2. Health reports must be verified after each power toggle.");
        System.out.println("3. Default deployment region: " + DEFAULT_REGION);
        System.out.println("4. Memory allocation must not exceed node capacity.");
        System.out.println("========================================");
    }
}
