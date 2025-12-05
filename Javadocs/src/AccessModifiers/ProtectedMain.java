package AccessModifiers;
class Animal {
    protected String type = "Mammal";

    protected void displayType() {
        System.out.println("Type: " + type);
    }
}

// Subclass in another package
class Dog extends Animal {
    public void show() {
        System.out.println("Dog is a " + type); // ✅ allowed because of inheritance
    }
}

public class ProtectedMain {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.show();
    }
}

