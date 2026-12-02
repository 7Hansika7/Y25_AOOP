public class AntiPatterns_MagicNumbers_After {
    static class Parking {
        private static final double HOURLY_RATE = 50.0;

        double calculateFare(int hours) {
            return hours * HOURLY_RATE;
        }
    }

    public static void main(String[] args) {
        Parking parking = new Parking();
        System.out.println("Fare: " + parking.calculateFare(3));
    }
}
