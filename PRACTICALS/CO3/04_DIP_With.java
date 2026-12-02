public class DIP_With {
    interface PaymentMethod {
        void pay();
    }

    static class UPIPayment implements PaymentMethod {
        public void pay() {
            System.out.println("Payment through UPI");
        }
    }

    static class CardPayment implements PaymentMethod {
        public void pay() {
            System.out.println("Payment through Card");
        }
    }

    static class Booking {
        private PaymentMethod payment;

        public Booking(PaymentMethod payment) {
            this.payment = payment;
        }

        public void confirm() {
            payment.pay();
        }
    }

    public static void main(String[] args) {
        PaymentMethod method = new UPIPayment();
        Booking booking = new Booking(method);
        booking.confirm();

        PaymentMethod cardMethod = new CardPayment();
        Booking cardBooking = new Booking(cardMethod);
        cardBooking.confirm();
    }
}
