import java.util.LinkedList;
import java.util.Queue;

// ----------- RESERVATION (REQUEST OBJECT) -----------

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

    public void display() {
        System.out.println("Guest: " + guestName + " | Requested Room: " + roomType);
    }
}

// ----------- BOOKING REQUEST QUEUE -----------

class BookingRequestQueue {
    private Queue<Reservation> queue;

    public BookingRequestQueue() {
        queue = new LinkedList<>();
    }

    // Add request to queue (FIFO order preserved)
    public void addRequest(Reservation reservation) {
        queue.offer(reservation);
        System.out.println("Request added for " + reservation.getGuestName());
    }

    // View next request (without removing)
    public Reservation peekNext() {
        return queue.peek();
    }

    // Get all queued requests (for display)
    public void displayQueue() {
        System.out.println("\nCurrent Booking Queue:\n");
        for (Reservation r : queue) {
            r.display();
        }
    }
}

// ----------- MAIN APPLICATION -----------

public class Uc5 {
    public static void main(String[] args) {

        // Initialize booking queue
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Simulate guest requests
        Reservation r1 = new Reservation("Ashif", "Single");
        Reservation r2 = new Reservation("Rahul", "Suite");
        Reservation r3 = new Reservation("Neha", "Double");

        // Add requests (arrival order)
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Display queue (FIFO order)
        bookingQueue.displayQueue();

        // Peek next request (no removal, no processing)
        System.out.println("\nNext request to process:");
        Reservation next = bookingQueue.peekNext();
        if (next != null) {
            next.display();
        }
    }
}