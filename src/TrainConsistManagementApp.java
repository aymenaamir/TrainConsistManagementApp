import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

// 1. Define the Bogie class to store attributes
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    public String getName() {
        return name;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return String.format("Bogie: %-15s | Capacity: %d", name, capacity);
    }
}

public class TrainConsistManagementApp {
    public static void main(String[] args) {
        // 2. Create a List to store Bogie objects
        List<Bogie> passengerBogies = new ArrayList<>();

        // 3. Add passenger bogies to the list
        passengerBogies.add(new Bogie("Sleeper", 72));
        passengerBogies.add(new Bogie("AC Chair Car", 56));
        passengerBogies.add(new Bogie("First Class", 24));
        passengerBogies.add(new Bogie("General", 90));
        passengerBogies.add(new Bogie("Executive Class", 42));

        System.out.println("--- Unsorted Bogie List ---");
        passengerBogies.forEach(System.out::println);

        // 4. Sort bogies by capacity using Comparator (Ascending)
        // For Descending order, use: Comparator.comparingInt(Bogie::getCapacity).reversed()
        passengerBogies.sort(Comparator.comparingInt(Bogie::getCapacity));

        System.out.println("\n--- Sorted Bogies (By Capacity - Low to High) ---");
        for (Bogie b : passengerBogies) {
            System.out.println(b);
        }

        System.out.println("\nSorting complete. Optimal capacity planning enabled.");
    }
}