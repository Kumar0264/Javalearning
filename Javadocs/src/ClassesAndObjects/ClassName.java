package ClassesAndObjects;

class ClassName {
    // Fields (attributes / variables)
    String name;
    int age;

    // Method (behavior)
    void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Classes {
    public static void main(String[] args) {
        // Creating objects
        ClassName obj1 = new ClassName();
        ClassName obj2 = new ClassName();

        // Assigning values
        obj1.name = "Alice";
        obj1.age = 21;

        obj2.name = "Bob";
        obj2.age = 25;

        // Calling methods
        obj1.displayInfo();
        obj2.displayInfo();
    }
}
