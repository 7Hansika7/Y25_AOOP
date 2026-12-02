// Section 1.3: Invariants
public class InvariantsDemo {
    enum SpotStatus { AVAILABLE, OCCUPIED }

    static class ParkingSpot {
        private SpotStatus status = SpotStatus.AVAILABLE;
        private String vehicleNumber = null;

        public void parkVehicle(String vehicle) {
            if (status == SpotStatus.OCCUPIED) {
                throw new IllegalStateException("Spot already occupied");
            }
            if (vehicle == null || vehicle.isBlank()) {
                throw new IllegalArgumentException("Invalid vehicle");
            }
            vehicleNumber = vehicle;
            status = SpotStatus.OCCUPIED;
        }

        public SpotStatus getStatus() { return status; }
        public String getVehicleNumber() { return vehicleNumber; }
    }

    public static void main(String[] args) {
        ParkingSpot spot = new ParkingSpot();
        System.out.println("Initial: status=" + spot.getStatus() + ", vehicle=" + spot.getVehicleNumber());
        spot.parkVehicle("TS09AB1234");
        System.out.println("After parking: status=" + spot.getStatus() + ", vehicle=" + spot.getVehicleNumber());
    }
}
