package AccessModifiers;
class Student {   // default class
    String name = "John";  // default variable

    void display() {       // default method
        System.out.println("Name: " + name);
    }
}

public class Default{
    public static void main(String[] args) {
        Student s = new Student();
        System.out.println(s.name);  // ✅ accessible (same package)
        s.display();
    }
}
