public class DIP_Without {
    static class UPIPayment {
        public void pay() {
            System.out.println("Payment through UPI");
        }
    }

    static class Booking {
        private UPIPayment payment = new UPIPayment();

        public void confirm() {
            payment.pay();
        }
    }

    public static void main(String[] args) {
        Booking booking = new Booking();
        booking.confirm();
    }
}
