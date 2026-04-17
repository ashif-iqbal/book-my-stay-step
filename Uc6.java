import java.util.*;

// ----------- RESERVATION (REQUEST) -----------

class Reservation {
    private String guestName;
    private String roomType;

    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }

    public String getGuestName() {
        return guestName;
    }

    public String getRoomType() {
        return roomType;
    }
}

// ----------- INVENTORY SERVICE -----------

class RoomInventory {
    private Map<String, Integer> inventory;

    public RoomInventory() {
        inventory = new HashMap<>();
        inventory.put("Single", 2);
        inventory.put("Double", 1);
        inventory.put("Suite", 1);
    }

    public int getAvailability(String roomType) {
        return inventory.getOrDefault(roomType, 0);
    }

    public void decrement(String roomType) {
        inventory.put(roomType, inventory.get(roomType) - 1);
    }

    public void displayInventory() {
        System.out.println("\nInventory State:");
        for (Map.Entry<String, Integer> entry : inventory.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}

// ----------- BOOKING QUEUE -----------

class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    public void addRequest(Reservation r) {
        queue.offer(r);
    }

    public Reservation getNext() {
        return queue.poll(); // FIFO
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}

// ----------- BOOKING SERVICE -----------

class BookingService {

    // Track ALL allocated room IDs (global uniqueness)
    private Set<String> allocatedRoomIds = new HashSet<>();

    // Track per-room-type allocations
    private Map<String, Set<String>> roomAllocations = new HashMap<>();

    // Generate unique room ID
    private String generateRoomId(String roomType) {
        String id;
        do {
            id = roomType + "-" + UUID.randomUUID().toString().substring(0, 5);
        } while (allocatedRoomIds.contains(id)); // ensure uniqueness

        return id;
    }

    // Core allocation logic
    public void processBookings(BookingRequestQueue queue, RoomInventory inventory) {

        while (!queue.isEmpty()) {

            Reservation req = queue.getNext();
            String type = req.getRoomType();

            System.out.println("\nProcessing request for " + req.getGuestName());

            // Check availability
            if (inventory.getAvailability(type) <= 0) {
                System.out.println("Booking FAILED: No " + type + " rooms available.");
                continue;
            }

            // Generate unique room ID
            String roomId = generateRoomId(type);

            // Ensure set exists for room type
            roomAllocations.putIfAbsent(type, new HashSet<>());

            // Add to allocation tracking
            roomAllocations.get(type).add(roomId);
            allocatedRoomIds.add(roomId);

            // Update inventory (immediate consistency)
            inventory.decrement(type);

            // Confirm booking
            System.out.println("Booking CONFIRMED for " + req.getGuestName());
            System.out.println("Assigned Room ID: " + roomId);
        }
    }

    // Display allocations
    public void displayAllocations() {
        System.out.println("\nRoom Allocations:");
        for (Map.Entry<String, Set<String>> entry : roomAllocations.entrySet()) {
            System.out.println(entry.getKey() + " → " + entry.getValue());
        }
    }
}

// ----------- MAIN -----------

public class Uc6 {
    public static void main(String[] args) {

        // Initialize components
        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        BookingService service = new BookingService();

        // Add booking requests (FIFO order)
        queue.addRequest(new Reservation("Ashif", "Single"));
        queue.addRequest(new Reservation("Rahul", "Single"));
        queue.addRequest(new Reservation("Neha", "Single")); // should fail
        queue.addRequest(new Reservation("Aman", "Suite"));

        // Process queue
        service.processBookings(queue, inventory);

        // Show final state
        service.displayAllocations();
        inventory.displayInventory();
    }
}