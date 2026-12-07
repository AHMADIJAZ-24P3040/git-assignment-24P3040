public class GradeTracker {

    public static void main(String[] args) {

        Student s1 = new Student("Ali", "24P3001", 85);
        Student s2 = new Student("Ahmed", "24P3002", 92);
        Student s3 = new Student("Usman", "24P3003", 76);

        System.out.println(s1.name + " Average: " + s1.average());
        System.out.println(s2.name + " Average: " + s2.average());
        System.out.println(s3.name + " Average: " + s3.average());
    }
}
