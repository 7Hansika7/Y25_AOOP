public class AntiPatterns_MagicNumbers_Before {
    static class Parking {
        double calculateFare(int hours) {
            return hours * 50;
        }
    }

    public static void main(String[] args) {
        Parking parking = new Parking();
        System.out.println("Fare: " + parking.calculateFare(3));
    }
}
