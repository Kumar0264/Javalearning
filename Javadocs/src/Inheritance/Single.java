package Inheritance;

// Parent Class
class Animal1 {
    void eat() {
        System.out.println("Animal is eating...");
    }
}

// Child Class
class Dog1 extends Animal1 {
    void bark() {
        System.out.println("Dog is barking...");
    }
}

// Main Class
public class Single {
    public static void main(String[] args) {
        Dog1 d = new Dog1();
        d.eat();  // inherited from Animal
        d.bark(); // own method
    }
}
