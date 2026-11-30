// Section 1.2: Postconditions
import java.util.Locale;

public class PostconditionsDemo {
    record CustomerId(int value) {}
    record ParkingSpotId(int value) {}
    record Money(long paise, String currency) {
        @Override
        public String toString() {
            return String.format(Locale.ROOT, "%s %d.%02d", currency, paise / 100, paise % 100);
        }
    }
    enum BookingStatus { PENDING, CONFIRMED }
    enum SpotStatus { AVAILABLE, OCCUPIED }

    static class Booking {
        private final BookingStatus status;
        public Booking(BookingStatus status) { this.status = status; }
        public BookingStatus getStatus() { return status; }
    }

    static class Waypoint {
        public Booking reserve(CustomerId customerId, ParkingSpotId spotId, String vehicle, int hours, Money amount) {
            // Postconditions guaranteed on successful completion:
            // Booking record created, payment successful, status CONFIRMED, spot OCCUPIED
            SpotStatus spotStatus = SpotStatus.OCCUPIED;
            Booking booking = new Booking(BookingStatus.CONFIRMED);
            assert booking.getStatus() == BookingStatus.CONFIRMED;
            assert spotStatus == SpotStatus.OCCUPIED;
            return booking;
        }
    }

    public static void main(String[] args) {
        Waypoint waypoint = new Waypoint();
        Booking booking = waypoint.reserve(
            new CustomerId(101),
            new ParkingSpotId(201),
            "TS09AB1234",
            2,
            new Money(5000, "INR")
        );
        System.out.println(booking.getStatus());
    }
}
