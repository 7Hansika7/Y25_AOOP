public class SOLID_SRP_Correct {
    static class Student {
        void calculateMarks() {
            System.out.println("Calculating marks");
        }
    }

    static class StudentRepository {
        void save() {
            System.out.println("Saving student");
        }
    }

    static class StudentReport {
        void generate() {
            System.out.println("Generating report");
        }
    }

    public static void main(String[] args) {
        Student student = new Student();
        StudentRepository repo = new StudentRepository();
        StudentReport report = new StudentReport();

        student.calculateMarks();
        repo.save();
        report.generate();
    }
}
