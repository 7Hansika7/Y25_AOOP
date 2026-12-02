public class Pattern_Decorator {
    interface ParkingService {
        void provideService();
    }

    static class BasicParking implements ParkingService {
        public void provideService() {
            System.out.println("Basic parking provided");
        }
    }

    static abstract class ParkingDecorator implements ParkingService {
        protected ParkingService service;

        ParkingDecorator(ParkingService service) {
            this.service = service;
        }
    }

    static class CarWash extends ParkingDecorator {
        CarWash(ParkingService service) {
            super(service);
        }

        public void provideService() {
            service.provideService();
            System.out.println("Car washing added");
        }
    }

    static class SecurityService extends ParkingDecorator {
        SecurityService(ParkingService service) {
            super(service);
        }

        public void provideService() {
            service.provideService();
            System.out.println("Security monitoring added");
        }
    }

    public static void main(String[] args) {
        ParkingService service = new BasicParking();
        service = new CarWash(service);
        service = new SecurityService(service);
        service.provideService();
    }
}
