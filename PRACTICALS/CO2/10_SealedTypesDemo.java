// Section 6: Sealed Types
public class SealedTypesDemo {
    sealed static class ParkingSpot
        permits CarParkingSpot, BikeParkingSpot, ElectricParkingSpot {
        public void display() {
            System.out.println("Parking spot: " + getClass().getSimpleName());
        }
    }

    static final class CarParkingSpot extends ParkingSpot {}
    static final class BikeParkingSpot extends ParkingSpot {}
    static final class ElectricParkingSpot extends ParkingSpot {}

    public static void main(String[] args) {
        ParkingSpot[] spots = {
            new CarParkingSpot(),
            new BikeParkingSpot(),
            new ElectricParkingSpot()
        };
        for (ParkingSpot spot : spots) {
            spot.display();
        }
    }
}
