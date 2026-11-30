// Section 1.1: Preconditions
public class PreconditionsDemo {
    public void reserveParking(String vehicleNumber, int hours) {
        if (vehicleNumber == null || vehicleNumber.isBlank()) {
            throw new IllegalArgumentException("Invalid vehicle number");
        }
        if (hours <= 0) {
            throw new IllegalArgumentException("Hours must be positive");
        }
        System.out.println("Parking reserved for " + vehicleNumber + " (" + hours + " hrs)");
    }

    public static void main(String[] args) {
        PreconditionsDemo demo = new PreconditionsDemo();
        demo.reserveParking("TS09AB1234", 2);
        try {
            demo.reserveParking("", 2);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught expected precondition failure: " + e.getMessage());
        }
    }
}
