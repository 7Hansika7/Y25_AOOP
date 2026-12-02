public class BlastRadius_Improved {
    interface PaymentMethod {
        void pay(double amount);
    }

    static class UPIPayment implements PaymentMethod {
        public void pay(double amount) {
            System.out.println("UPI payment: " + amount);
        }
    }

    static class CardPayment implements PaymentMethod {
        public void pay(double amount) {
            System.out.println("Card payment: " + amount);
        }
    }

    static class Booking {
        private PaymentMethod paymentMethod;

        public Booking(PaymentMethod paymentMethod) {
            this.paymentMethod = paymentMethod;
        }

        public void confirmBooking() {
            System.out.println("Booking confirmed");
            paymentMethod.pay(500);
        }
    }

    public static void main(String[] args) {
        Booking upiBooking = new Booking(new UPIPayment());
        upiBooking.confirmBooking();

        Booking cardBooking = new Booking(new CardPayment());
        cardBooking.confirmBooking();
    }
}
