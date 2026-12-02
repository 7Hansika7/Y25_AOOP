public class GodClass_Teardown {
    static class CustomerService {
        void registerCustomer() {
            System.out.println("Customer registered");
        }
    }

    static class BookingService {
        void createBooking() {
            System.out.println("Booking created");
        }

        void cancelBooking() {
            System.out.println("Booking cancelled");
        }
    }

    static class PaymentService {
        void processPayment() {
            System.out.println("Payment processed");
        }
    }

    static class NotificationService {
        void sendNotification() {
            System.out.println("Notification sent");
        }
    }

    static class ReportService {
        void generateReport() {
            System.out.println("Report generated");
        }
    }

    static class ParkingRepository {
        void save() {
            System.out.println("Data saved");
        }
    }

    public static void main(String[] args) {
        new CustomerService().registerCustomer();
        BookingService booking = new BookingService();
        booking.createBooking();
        new PaymentService().processPayment();
        new NotificationService().sendNotification();
        new ReportService().generateReport();
        booking.cancelBooking();
        new ParkingRepository().save();
    }
}
