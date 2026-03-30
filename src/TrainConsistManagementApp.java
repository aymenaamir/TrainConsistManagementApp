import java.util.HashMap;
import java.util.Map;

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // 1. Create a HashMap to store Bogie Name (String) and Capacity (Integer)
        HashMap<String, Integer> bogieCapacityMap = new HashMap<>();

        // 2. Insert bogie-capacity mapping using the put() method
        bogieCapacityMap.put("Sleeper", 72);
        bogieCapacityMap.put("AC Chair Car", 56);
        bogieCapacityMap.put("First Class", 24);
        bogieCapacityMap.put("General", 90);
        bogieCapacityMap.put("Luggage Van", 10); // Capacity in tons or units

        System.out.println("--- Train Bogie Capacity Mapping ---");

        // 3. Iterate through the map using entrySet() to display details
        for (Map.Entry<String, Integer> entry : bogieCapacityMap.entrySet()) {
            String bogieName = entry.getKey();
            Integer capacity = entry.getValue();

            System.out.println("Bogie Type: " + bogieName + " | Capacity: " + capacity);
        }

        // 4. Fast Lookup Example
        System.out.println("\nChecking capacity for 'Sleeper'...");
        if (bogieCapacityMap.containsKey("Sleeper")) {
            System.out.println("The capacity of a Sleeper bogie is: " + bogieCapacityMap.get("Sleeper"));
        }

        System.out.println("\nMapping complete. System ready for analytics.");
    }
}