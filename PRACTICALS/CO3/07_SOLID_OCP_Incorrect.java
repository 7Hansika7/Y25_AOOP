public class SOLID_OCP_Incorrect {
    static class Payment {
        void pay(String type) {
            if (type.equals("UPI")) {
                System.out.println("UPI payment");
            } else if (type.equals("CARD")) {
                System.out.println("Card payment");
            }
        }
    }

    public static void main(String[] args) {
        Payment payment = new Payment();
        payment.pay("UPI");
        payment.pay("CARD");
    }
}
