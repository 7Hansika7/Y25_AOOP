// Section 7: Role Seams
import java.util.Locale;

public class RoleSeamsDemo {
    record Money(long paise, String currency) {
        @Override
        public String toString() {
            return String.format(Locale.ROOT, "%s %d.%02d", currency, paise / 100, paise % 100);
        }
    }

    interface PaymentMethod {
        void pay(Money amount);
    }

    static class UPIPayment implements PaymentMethod {
        @Override
        public void pay(Money amount) {
            System.out.println("UPI payment: " + amount);
        }
    }

    static class CardPayment implements PaymentMethod {
        @Override
        public void pay(Money amount) {
            System.out.println("Card payment: " + amount);
        }
    }

    static class BookingService {
        private final PaymentMethod paymentMethod;

        public BookingService(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public void confirmBooking(Money amount) {
            paymentMethod.pay(amount);
            System.out.println("Booking confirmed");
        }
    }

    public static void main(String[] args) {
        PaymentMethod payment = new UPIPayment();
        BookingService service = new BookingService(payment);
        service.confirmBooking(new Money(10000, "INR"));

        // Switching implementation via the role seam
        PaymentMethod cardPayment = new CardPayment();
        BookingService cardService = new BookingService(cardPayment);
        cardService.confirmBooking(new Money(10000, "INR"));
    }
}
