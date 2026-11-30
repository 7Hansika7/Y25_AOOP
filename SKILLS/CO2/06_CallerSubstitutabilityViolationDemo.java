// Section 3: Caller-Side Substitutability Violations (Incorrect Caller Code)
public class CallerSubstitutabilityViolationDemo {
    static class ParkingSpot {
        public void parkVehicle(String vehicle) {
            System.out.println("Vehicle parked");
        }
    }

    static class CarParkingSpot extends ParkingSpot {}
    static class BikeParkingSpot extends ParkingSpot {}

    public static void main(String[] args) {
        ParkingSpot spot = new BikeParkingSpot();
        if (spot instanceof BikeParkingSpot) {
            System.out.println("Checking bike rules");
        } else if (spot instanceof CarParkingSpot) {
            System.out.println("Checking car rules");
        }
        spot.parkVehicle("TS09AB1234");
    }
}
