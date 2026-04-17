import java.util.*;

// ----------- RESERVATION -----------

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

// ----------- THREAD-SAFE INVENTORY -----------

class RoomInventory {
    private Map<String, Integer> inventory = new HashMap<>();

    public RoomInventory() {
        inventory.put("Single", 1); // intentionally small to expose race conditions
    }

    // CRITICAL SECTION
    public synchronized boolean allocateRoom(String type) {

        int available = inventory.getOrDefault(type, 0);

        if (available <= 0) {
            return false;
        }

        // simulate delay (to expose race condition if not synchronized)
        try { Thread.sleep(50); } catch (Exception e) {}

        inventory.put(type, available - 1);
        return true;
    }

    public void display() {
        System.out.println("Inventory: " + inventory);
    }
}

// ----------- SHARED QUEUE -----------

class BookingRequestQueue {
    private Queue<Reservation> queue = new LinkedList<>();

    // synchronized → thread-safe add
    public synchronized void addRequest(Reservation r) {
        queue.offer(r);
    }

    // synchronized → thread-safe poll
    public synchronized Reservation getNext() {
        return queue.poll();
    }
}

// ----------- BOOKING PROCESSOR (THREAD) -----------

class BookingProcessor extends Thread {

    private BookingRequestQueue queue;
    private RoomInventory inventory;

    public BookingProcessor(BookingRequestQueue queue, RoomInventory inventory) {
        this.queue = queue;
        this.inventory = inventory;
    }

    @Override
    public void run() {

        while (true) {

            Reservation r;

            // safely get request
            synchronized (queue) {
                r = queue.getNext();
            }

            if (r == null) break;

            System.out.println(Thread.currentThread().getName() +
                    " processing " + r.getGuestName());

            // CRITICAL SECTION → allocation
            boolean success = inventory.allocateRoom(r.getRoomType());

            if (success) {
                System.out.println("✅ Booking CONFIRMED for " + r.getGuestName());
            } else {
                System.out.println("❌ Booking FAILED for " + r.getGuestName());
            }
        }
    }
}

// ----------- MAIN -----------

public class Uc11 {
    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();

        // Simulate concurrent requests
        queue.addRequest(new Reservation("Guest1", "Single"));
        queue.addRequest(new Reservation("Guest2", "Single"));
        queue.addRequest(new Reservation("Guest3", "Single"));

        // Multiple threads (guests hitting system)
        Thread t1 = new BookingProcessor(queue, inventory);
        Thread t2 = new BookingProcessor(queue, inventory);
        Thread t3 = new BookingProcessor(queue, inventory);

        t1.start();
        t2.start();
        t3.start();

        // wait for all threads to finish
        try {
            t1.join();
            t2.join();
            t3.join();
        } catch (Exception e) {}

        // Final state
        inventory.display();
    }
}