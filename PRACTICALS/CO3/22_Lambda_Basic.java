public class Lambda_Basic {
    interface Payment {
        void pay();
    }

    public static void main(String[] args) {
        // Without lambda
        Payment paymentWithoutLambda = new Payment() {
            public void pay() {
                System.out.println("Payment successful (Anonymous class)");
            }
        };
        paymentWithoutLambda.pay();

        // With lambda
        Payment paymentWithLambda = () -> System.out.println("Payment successful");
        paymentWithLambda.pay();
    }
}
