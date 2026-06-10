/**
 * Main - Entry Point
 *
 * Tests the full cloud infrastructure setup:
 * ComputeNode, DatabaseNode, DatacenterConfig, and polymorphic usage
 * via CloudResource arrays and Monitorable lists (Optional Challenge).
 */
public class Main {

    public static void main(String[] args) {

        // Step 1: Print Standard Operating Procedures
        DatacenterConfig.printSop();
        System.out.println();

        // Step 2: Instantiate a ComputeNode and a DatabaseNode
        ComputeNode node1 = new ComputeNode("C-01", 16);
        DatabaseNode node2 = new DatabaseNode("DB-01", 2000);

        // Step 3: Toggle power ON for both nodes
        System.out.println("--- Toggling Power ---");
        node1.togglePower();
        node2.togglePower();
        System.out.println();

        // Step 4: Allocate memory on both nodes
        System.out.println("--- Allocating Memory ---");
        node1.allocateMemory(32);
        node2.allocateMemory(32);
        System.out.println();

        // Step 5: Print health reports for both nodes
        System.out.println("--- Health Reports ---");
        System.out.println(node1.generateHealthReport());
        System.out.println(node2.generateHealthReport());
        System.out.println();

        // ---------------------------------------------------------------
        // OPTIONAL CHALLENGE: Polymorphism
        // Using an array of CloudResource to handle nodes uniformly
        // ---------------------------------------------------------------
        System.out.println("--- Polymorphism Demo (CloudResource array) ---");
        CloudResource[] cluster = { node1, node2 };

        for (CloudResource resource : cluster) {
            // togglePower() is defined in CloudResource — works for all subtypes
            resource.togglePower();                  // Turn OFF
            resource.allocateMemory(16);             // Each subtype prints its own message
            resource.togglePower();                  // Turn back ON
        }
        System.out.println();

        // Using a Monitorable reference to call interface methods
        System.out.println("--- Polymorphism Demo (Monitorable interface) ---");
        Monitorable[] monitors = { node1, node2 };

        for (Monitorable monitor : monitors) {
            System.out.println(monitor.generateHealthReport());
            System.out.println("Uptime: " + monitor.getUptime() + " hours");
            System.out.println();
        }
    }
}
