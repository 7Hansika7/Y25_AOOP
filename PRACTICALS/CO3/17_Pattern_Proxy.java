public class Pattern_Proxy {
    interface ParkingReport {
        void generateReport();
    }

    static class RealParkingReport implements ParkingReport {
        public void generateReport() {
            System.out.println("Generating parking report");
        }
    }

    static class ParkingReportProxy implements ParkingReport {
        private RealParkingReport report;
        private boolean authorized;

        ParkingReportProxy(boolean authorized) {
            this.authorized = authorized;
        }

        public void generateReport() {
            if (!authorized) {
                System.out.println("Access denied");
                return;
            }
            if (report == null) {
                report = new RealParkingReport();
            }
            System.out.println("Access granted");
            report.generateReport();
        }
    }

    public static void main(String[] args) {
        ParkingReport report = new ParkingReportProxy(false);
        report.generateReport();

        ParkingReport authorizedReport = new ParkingReportProxy(true);
        authorizedReport.generateReport();
    }
}
