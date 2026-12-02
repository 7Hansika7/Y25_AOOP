public class AntiPatterns_DuplicateCode_After {
    static class FareCalculator {
        double calculateFare(double rate, int hours) {
            return rate * hours;
        }
    }

    public static void main(String[] args) {
        FareCalculator calculator = new FareCalculator();
        System.out.println("Car fare: " + calculator.calculateFare(50, 2));
        System.out.println("Bike fare: " + calculator.calculateFare(20, 2));
    }
}
