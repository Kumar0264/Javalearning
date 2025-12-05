package constructor;

class Student2 {
    String name;
    int age;

    // Default constructor
    Student2() {
        name = "Unknown";
        age = 0;
    }

    // Parameterized constructor
    Student2(String n, int a) {
        name = n;
        age = a;
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        Student2 s1 = new Student2(); // calls default
        Student2 s2 = new Student2("Alice", 20); // calls parameterized

        System.out.println(s1.name + " " + s1.age);
        System.out.println(s2.name + " " + s2.age);
    }
}
