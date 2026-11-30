// Section 4: Interfaces
import java.util.Locale;

public class InterfacesDemo {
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
            System.out.println("Paid using UPI: " + amount);
        }
    }

    static class CardPayment implements PaymentMethod {
        @Override
        public void pay(Money amount) {
            System.out.println("Paid using Card: " + amount);
        }
    }

    public static void main(String[] args) {
        PaymentMethod payment = new UPIPayment();
        payment.pay(new Money(5000, "INR"));
        payment = new CardPayment();
        payment.pay(new Money(5000, "INR"));
    }
}
