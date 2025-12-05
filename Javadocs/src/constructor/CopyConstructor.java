package constructor;

class Student1 {
    String name;
    int age;

    // Parameterized constructor
    Student1(String n, int a) {
        name = n;
        age = a;
    }

    // Copy constructor
    Student1(Student1 s) {
        name = s.name;
        age = s.age;
    }
}

public class CopyConstructor {
    public static void main(String[] args) {
        Student1 s1 = new Student1("Alice", 20);

        Student1 s2 = new Student1(s1); // copy constructor

        System.out.println(s1.name + " " + s1.age);
        System.out.println(s2.name + " " + s2.age);
    }
}
