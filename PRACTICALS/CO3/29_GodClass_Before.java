public class GodClass_Before {
    static class ParkingManagement {
        void registerCustomer() {
            System.out.println("Registering customer");
        }

        void calculateFare() {
            System.out.println("Calculating fare");
        }

        void processPayment() {
            System.out.println("Processing payment");
        }

        void sendNotification() {
            System.out.println("Sending notification");
        }

        void generateReport() {
            System.out.println("Generating report");
        }

        void cancelBooking() {
            System.out.println("Cancelling booking");
        }

        void saveToDatabase() {
            System.out.println("Saving data");
        }
    }

    public static void main(String[] args) {
        ParkingManagement pm = new ParkingManagement();
        pm.registerCustomer();
        pm.calculateFare();
        pm.processPayment();
        pm.sendNotification();
        pm.generateReport();
        pm.cancelBooking();
        pm.saveToDatabase();
    }
}
