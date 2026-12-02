public class SOLID_LSP {
    static abstract class ParkingSpot {
        abstract double calculateFare(int hours);
    }

    static class CarParkingSpot extends ParkingSpot {
        double calculateFare(int hours) {
            return hours * 50;
        }
    }

    static class BikeParkingSpot extends ParkingSpot {
        double calculateFare(int hours) {
            return hours * 20;
        }
    }

    public static void main(String[] args) {
        ParkingSpot carSpot = new CarParkingSpot();
        ParkingSpot bikeSpot = new BikeParkingSpot();
        System.out.println("Car fare (3 hrs): " + carSpot.calculateFare(3));
        System.out.println("Bike fare (3 hrs): " + bikeSpot.calculateFare(3));
    }
}
