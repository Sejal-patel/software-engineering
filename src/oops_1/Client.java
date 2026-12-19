public class Client {

    public static void main(String[] args) {
        Student student = new Student();
        System.out.println("Student object created successfully." + student);
        student.name = "John Doe";
        student.email = "john.doe@example.com";
        student.universityName = "XYZ University";
        student.age = 20;
        System.out.println(student.name);
        System.out.println(student.email);
        System.out.println(student.universityName);
        System.out.println(student.age);
    }
}
