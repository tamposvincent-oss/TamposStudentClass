public class Student {

    String name;
    int age;
    String course;

    void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
        System.out.println();
    }

    public static void main(String[] args) {

        Student s1 = new Student();
        s1.name = "Vincent Tampos";
        s1.age = 19;
        s1.course = "BSIT";
        s1.displayInfo();

        Student s2 = new Student();
        s2.name = "Rico Talong";
        s2.age = 39;
        s2.course = "BSIT";
        s2.displayInfo();
    }
}