package design_patterns.builder;
import java.util.HashMap;
import java.util.Map;

public class Client {
    public static void main(String[] args) {
        Student student = new Student("John Doe", 85, 2023, 2027, 1234567890, "john.doe@example.com");
        System.out.println("Student created: " + student);

        Map<String, Object> studentData = new HashMap<>();
        studentData.put("name", "Jane Doe");
        studentData.put("psp", 90);
        studentData.put("batch", 2023);
        studentData.put("gradyear", 2027);
        // studentData.put("gradyear", "2027"); // parsing error as user can pass any value since the map accepts Object type.
        studentData.put("mobileNo", 987654321);
        studentData.put("email", "jane.doe@example.com");

        Student studentFromMap = new Student(studentData);
        System.out.println("Student created from map: " + studentFromMap);

        // Builder builder = Student.getBuilder();
        // builder.setName("Alice Doe");
        // builder.setPsp(95);
        // builder.setBatch(2023);
        // builder.setGradyear(2027);
        // builder.setMobileNo(123123123);
        // builder.setEmail("alice.doe@example.com");
        // Student studentFromBuilder = new Student(builder);
        // System.out.println("Student created from builder: " + studentFromBuilder);

        Student studentFromBuilder = Student.getBuilder()
                .setName("Alice Doe")
                .setPsp(95)
                .setBatch(2023)
                .setGradyear(2027)
                .setMobileNo(123123123)
                .setEmail("alice.doe@example.com")
                .build();
        System.out.println("Student created from builder: " + studentFromBuilder);
    }
}
