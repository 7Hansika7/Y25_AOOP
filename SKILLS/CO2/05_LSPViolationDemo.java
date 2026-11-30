// Section 2: Liskov Substitution Principle (LSP Violation)
public class LSPViolationDemo {
    static class ParkingSpot {
        public void parkVehicle(String vehicle) {
            System.out.println("Vehicle parked");
        }
    }

    static class ElectricChargingSpot extends ParkingSpot {
        @Override
        public void parkVehicle(String vehicle) {
            throw new UnsupportedOperationException("Charging required before parking");
        }
    }

    public static void main(String[] args) {
        ParkingSpot spot = new ElectricChargingSpot();
        try {
            spot.parkVehicle("EV123");
        } catch (UnsupportedOperationException e) {
            System.out.println("LSP Violation demonstrated: " + e.getMessage());
        }
    }
}
