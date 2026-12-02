public class BlastRadius_Before {
    static class Booking {
        public void confirmBooking() {
            System.out.println("Booking confirmed");
            System.out.println("Processing UPI payment");
        }
    }

    public static void main(String[] args) {
        Booking booking = new Booking();
        booking.confirmBooking();
    }
}
