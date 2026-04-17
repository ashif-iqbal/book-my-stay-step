import java.util.HashMap;
import java.util.Map;

// ----------- DOMAIN MODEL (Room) -----------

abstract class Room {
    protected String type;
    protected int beds;
    protected double price;

    public Room(String type, int beds, double price) {
        this.type = type;
        this.beds = beds;
        this.price = price;
    }

    public String getType() {
        return type;
    }

    public abstract void displayDetails();
}

class SingleRoom extends Room {
    public SingleRoom() {
        super("Single", 1, 1000.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Single Room | Beds: " + beds + " | Price: " + price);
    }
}

class DoubleRoom extends Room {
    public DoubleRoom() {
        super("Double", 2, 1800.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Double Room | Beds: " + beds + " | Price: " + price);
    }
}

class SuiteRoom extends Room {
    public SuiteRoom() {
        super("Suite", 3, 3500.0);
    }

    @Override
    public void displayDetails() {
        System.out.println("Suite Room  | Beds: " + beds + " | Price: " + price);
    }
}

// ----------- INVENTORY (STATE HOLDER) -----------

class RoomInventory {
    private HashMap<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single", 5);
        inventory.put("Double", 0); // intentionally unavailable
        inventory.put("Suite", 2);
    }

    // Read-only access
    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public Map<String, Integer> getAllAvailability() {
        return inventory;
    }
}

// ----------- SEARCH SERVICE (READ-ONLY) -----------

class SearchService {

    public void searchAvailableRooms(RoomInventory inventory, Room[] rooms) {

        System.out.println("Available Rooms:\n");

        for (Room room : rooms) {
            int available = inventory.getAvailability(room.getType());

            // Defensive check: only show available rooms
            if (available > 0) {
                room.displayDetails();
                System.out.println("Available: " + available);
                System.out.println();
            }
        }
    }
}

// ----------- MAIN APPLICATION -----------

public class Uc4 {
    public static void main(String[] args) {

        // Initialize inventory (state)
        RoomInventory inventory = new RoomInventory();

        // Initialize room domain objects
        Room[] rooms = {
                new SingleRoom(),
                new DoubleRoom(),
                new SuiteRoom()
        };

        // Search service (read-only)
        SearchService searchService = new SearchService();

        // Guest triggers search
        searchService.searchAvailableRooms(inventory, rooms);
    }
}