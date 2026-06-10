/**
 * CloudResource - Abstract Class
 *
 * Holds shared state for all server types. Cannot be deployed (instantiated) on its own.
 * Implements the Monitorable interface, but defers some method implementations
 * to its concrete subclasses.
 */
public abstract class CloudResource implements Monitorable {

    // Accessible by subclasses directly
    protected String resourceId;
    protected boolean isActive;

    /**
     * Constructor: Initializes the resource with a given ID.
     * All resources start in an inactive (OFF) state.
     *
     * @param resourceId A unique identifier for this cloud resource.
     */
    public CloudResource(String resourceId) {
        this.resourceId = resourceId;
        this.isActive = false;
    }

    /**
     * Toggles the power state of the resource (ON <-> OFF).
     * Prints a status message indicating the new state.
     */
    public void togglePower() {
        isActive = !isActive;
        String status = isActive ? "ON" : "OFF";
        System.out.println("Resource [" + resourceId + "] is now " + status);
    }

    /**
     * Abstract method: Each server type handles memory allocation differently.
     * Subclasses must provide their own implementation.
     *
     * @param gigabytes The amount of RAM in gigabytes to allocate.
     */
    public abstract void allocateMemory(int gigabytes);
}
