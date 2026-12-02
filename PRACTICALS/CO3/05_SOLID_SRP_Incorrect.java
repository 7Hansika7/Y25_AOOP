public class SOLID_SRP_Incorrect {
    static class Student {
        void calculateMarks() {
            System.out.println("Calculating marks");
        }

        void saveToDatabase() {
            System.out.println("Saving student");
        }

        void generateReport() {
            System.out.println("Generating report");
        }
    }

    public static void main(String[] args) {
        Student student = new Student();
        student.calculateMarks();
        student.saveToDatabase();
        student.generateReport();
    }
}
