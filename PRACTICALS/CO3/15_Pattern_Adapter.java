public class Pattern_Adapter {
    interface PaymentProcessor {
        void pay(double amount);
    }

    static class ExternalPaymentGateway {
        void makePayment(double amount) {
            System.out.println("External gateway payment: " + amount);
        }
    }

    static class PaymentAdapter implements PaymentProcessor {
        private ExternalPaymentGateway gateway;

        PaymentAdapter(ExternalPaymentGateway gateway) {
            this.gateway = gateway;
        }

        public void pay(double amount) {
            gateway.makePayment(amount);
        }
    }

    public static void main(String[] args) {
        ExternalPaymentGateway gateway = new ExternalPaymentGateway();
        PaymentProcessor payment = new PaymentAdapter(gateway);
        payment.pay(500);
    }
}
