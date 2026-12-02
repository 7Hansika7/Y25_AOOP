import java.lang.reflect.Field;

public class Reflection_PrivateField {
    static class Student {
        private String name = "Ramya";
    }

    public static void main(String[] args) throws Exception {
        Student student = new Student();
        Field field = Student.class.getDeclaredField("name");
        field.setAccessible(true);
        System.out.println(field.get(student));
    }
}
