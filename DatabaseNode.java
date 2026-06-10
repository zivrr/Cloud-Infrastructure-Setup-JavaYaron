/**
 * DatabaseNode - Concrete Class
 *
 * Represents a database server used for indexing and query workloads.
 * Inherits from CloudResource and provides implementations for all
 * abstract and interface methods.
 */
public class DatabaseNode extends CloudResource {

    // Private field: only accessible within this class
    private int storageCapacityGb;

    /**
     * Constructor: Initializes the database node with an ID and storage capacity.
     * Uses super() to initialize the parent's resourceId field.
     *
     * @param resourceId        A unique identifier for this database node.
     * @param storageCapacityGb The total storage capacity in gigabytes.
     */
    public DatabaseNode(String resourceId, int storageCapacityGb) {
        super(resourceId);                      // Calls CloudResource(String resourceId)
        this.storageCapacityGb = storageCapacityGb;
    }

    /**
     * Reserves the specified amount of RAM for database indexing operations.
     *
     * @param gigabytes The amount of RAM in gigabytes to reserve.
     */
    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Reserving " + gigabytes + " GB RAM for database indexing.");
    }

    /**
     * Generates a health report based on the database node's active status.
     *
     * @return A string describing whether the DB is online or offline.
     */
    @Override
    public String generateHealthReport() {
        if (isActive) {
            // שימוש בשדה storageCapacityGb
            return "DatabaseNode [" + resourceId + "] (" + storageCapacityGb + " GB Storage) Status: Online - All systems operational.";
        } else {
            return "DatabaseNode [" + resourceId + "] Status: Offline (Node is OFF)";
        }
    }

    /**
     * Returns the uptime of this database node in hours.
     *
     * @return 48 (dummy value representing 48 hours of uptime).
     */
    @Override
    public int getUptime() {
        return 48;
    }
}
