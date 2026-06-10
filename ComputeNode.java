/**
 * ComputeNode - Concrete Class
 *
 * Represents a compute server used for inference tasks.
 * Inherits from CloudResource and provides implementations for all
 * abstract and interface methods.
 */
public class ComputeNode extends CloudResource {

    // Private field: only accessible within this class
    private int cpuCores;

    /**
     * Constructor: Initializes the compute node with an ID and CPU core count.
     * Uses super() to initialize the parent's resourceId field.
     *
     * @param resourceId A unique identifier for this compute node.
     * @param cpuCores   The number of CPU cores available on this node.
     */
    public ComputeNode(String resourceId, int cpuCores) {
        super(resourceId);          // Calls CloudResource(String resourceId)
        this.cpuCores = cpuCores;
    }

    /**
     * Allocates the specified amount of RAM for compute / inference workloads.
     *
     * @param gigabytes The amount of RAM in gigabytes to allocate.
     */
    @Override
    public void allocateMemory(int gigabytes) {
        System.out.println("Allocating " + gigabytes + " GB RAM for compute inference tasks.");
    }

    /**
     * Generates a health report based on the node's active status.
     *
     * @return "Healthy" if the node is active (ON), "Unhealthy" otherwise.
     */
    @Override
    public String generateHealthReport() {
        if (isActive) {
            // שימוש בשדה cpuCores
            return "ComputeNode [" + resourceId + "] (" + cpuCores + " Cores) Status: Healthy";
        } else {
            return "ComputeNode [" + resourceId + "] Status: Unhealthy (Node is OFF)";
        }
    }

    /**
     * Returns the uptime of this compute node in hours.
     *
     * @return 24 (dummy value representing 24 hours of uptime).
     */
    @Override
    public int getUptime() {
        return 24;
    }
}
