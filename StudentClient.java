public class StudentClient {
    public static void main(String[] args) {

        // Create a student using the default constructor
        Student s1 = new Student();
        s1.setName("Roni");
        s1.setAge(21);
        s1.setGpa(3.8);
        s1.setMajor("Entrepreneurship");
        s1.setGradYear(2026);

        // Create a student using a parameterized constructor
        Student s2 = new Student("Jake", 22, 3.2, "Computer Science", 2025);

        // Print both students
        System.out.println(s1);
        System.out.println(s2);

        // Test honors method
        System.out.println("Is " + s1.getName() + " an honors student? " + s1.isHonors());
        System.out.println("Is " + s2.getName() + " an honors student? " + s2.isHonors());
    }
}
