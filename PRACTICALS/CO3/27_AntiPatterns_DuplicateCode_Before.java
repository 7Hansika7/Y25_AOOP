public class AntiPatterns_DuplicateCode_Before {
    static class CarBooking {
        void calculateFare() {
            System.out.println(2 * 50);
        }
    }

    static class BikeBooking {
        void calculateFare() {
            System.out.println(2 * 20);
        }
    }

    public static void main(String[] args) {
        new CarBooking().calculateFare();
        new BikeBooking().calculateFare();
    }
}
