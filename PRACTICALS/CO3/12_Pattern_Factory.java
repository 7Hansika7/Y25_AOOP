public class Pattern_Factory {
    static abstract class ParkingSpot {
        abstract void display();
    }

    static class CarParkingSpot extends ParkingSpot {
        void display() {
            System.out.println("Car parking spot");
        }
    }

    static class BikeParkingSpot extends ParkingSpot {
        void display() {
            System.out.println("Bike parking spot");
        }
    }

    static class ElectricParkingSpot extends ParkingSpot {
        void display() {
            System.out.println("Electric vehicle parking spot");
        }
    }

    static class ParkingSpotFactory {
        public static ParkingSpot createSpot(String type) {
            if (type.equalsIgnoreCase("CAR")) {
                return new CarParkingSpot();
            }
            if (type.equalsIgnoreCase("BIKE")) {
                return new BikeParkingSpot();
            }
            if (type.equalsIgnoreCase("ELECTRIC")) {
                return new ElectricParkingSpot();
            }
            throw new IllegalArgumentException("Invalid spot type");
        }
    }

    public static void main(String[] args) {
        ParkingSpot spot = ParkingSpotFactory.createSpot("CAR");
        spot.display();
    }
}
