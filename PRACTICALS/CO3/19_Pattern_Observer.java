import java.util.*;

public class Pattern_Observer {
    interface BookingObserver {
        void update(String message);
    }

    static class CustomerNotification implements BookingObserver {
        public void update(String message) {
            System.out.println("Customer notification: " + message);
        }
    }

    static class AdminNotification implements BookingObserver {
        public void update(String message) {
            System.out.println("Admin notification: " + message);
        }
    }

    static class BookingManager {
        private List<BookingObserver> observers = new ArrayList<>();

        public void addObserver(BookingObserver observer) {
            observers.add(observer);
        }

        public void removeObserver(BookingObserver observer) {
            observers.remove(observer);
        }

        public void confirmBooking() {
            System.out.println("Booking confirmed");
            notifyObservers("A new booking has been confirmed");
        }

        private void notifyObservers(String message) {
            for (BookingObserver observer : List.copyOf(observers)) {
                observer.update(message);
            }
        }
    }

    public static void main(String[] args) {
        BookingManager manager = new BookingManager();
        manager.addObserver(new CustomerNotification());
        manager.addObserver(new AdminNotification());
        manager.confirmBooking();
    }
}
