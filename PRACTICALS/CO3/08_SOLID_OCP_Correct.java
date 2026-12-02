public class SOLID_OCP_Correct {
    interface Payment {
        void pay();
    }

    static class UPI implements Payment {
        public void pay() {
            System.out.println("UPI payment");
        }
    }

    static class Card implements Payment {
        public void pay() {
            System.out.println("Card payment");
        }
    }

    public static void main(String[] args) {
        Payment upi = new UPI();
        Payment card = new Card();
        upi.pay();
        card.pay();
    }
}
