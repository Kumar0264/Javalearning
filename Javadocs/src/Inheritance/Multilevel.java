package Inheritance;
// Base Class
class Animal2 {
    void eat() {
        System.out.println("Animal is eating...");
    }
}

// Intermediate Class
class Dog2 extends Animal2 {
    void bark() {
        System.out.println("Dog is barking...");
    }
}

// Derived Class
class Puppy extends Dog2 {
    void weep() {
        System.out.println("Puppy is weeping...");
    }
}

// Main Class
public class Multilevel {
    public static void main(String[] args) {
        Puppy p = new Puppy();
        p.eat();   // from Animal
        p.bark();  // from Dog
        p.weep();  // from Puppy
    }
}

