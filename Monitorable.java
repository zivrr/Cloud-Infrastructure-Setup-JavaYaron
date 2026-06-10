/**
 * Monitorable - Interface
 *
 * Every piece of hardware in the infrastructure must implement this contract
 * to ensure observability for low latency and high availability.
 */
public interface Monitorable {

    /**
     * Generates a health status report for the resource.
     * @return A String describing the current health status.
     */
    String generateHealthReport();

    /**
     * Returns the uptime of the resource in hours.
     * @return An integer representing uptime in hours.
     */
    int getUptime();
}
