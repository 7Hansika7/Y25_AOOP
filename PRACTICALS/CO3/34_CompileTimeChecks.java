public class CompileTimeChecks {
    @FunctionalInterface
    interface Payment {
        void pay();
    }

    public static void main(String[] args) {
        // int hours = "Two"; // Compile-time error: incompatible types
        int hours = 2;
        System.out.println("Hours: " + hours);

        Payment payment = () -> System.out.println("Payment executed via @FunctionalInterface");
        payment.pay();
    }
}
