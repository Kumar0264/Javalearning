package Inheritance;

// Parent Class
class  Animal3 {
    void eat() {
        System.out.println("Animal is eating...");
    }

    void bark() {
        System.out.println("Barking Dog Seldom Bites...");
    }
}
// Child Class 1
class Dog3 extends Animal3 {
    void bark() {
        System.out.println("Dog is barking...");
    }
}

// Child Class 2
class Cat3 extends Animal3 {
    void meow() {
        System.out.println("Cat is meowing...");
    }
}

// Main Class
public class Hierarchical {
    public static void main(String[] args) {
        Animal3 ani = new Dog3();
        ani.bark();
        ani.eat();

        Dog3 d = new Dog3();
        d.eat();   // from Animal
        d.bark();  // from Dog

        Cat3 c = new Cat3();
        c.eat();   // from Animal
        c.meow();  // from Cat
    }
}







//// Parent Class
//class Person {
//    String name;
//    int age;
//
//    void displayInfo() {
//        System.out.println("Name: " + name + ", Age: " + age);
//    }
//}
//
/// / Child Class
//class Student extends Person {
//    String grade;
//
//    void displayStudent() {
//        displayInfo(); // reuse parent method
//        System.out.println("Grade: " + grade);
//    }
//}
//
//// Another Child Class
//class Teacher extends Person {
//    String subject;
//
//    void displayTeacher() {
//        displayInfo(); // reuse parent method
//        System.out.println("Subject: " + subject);
//    }
//}
//
//// Main
//public class Main {
//    public static void main(String[] args) {
//        Student s = new Student();
//        s.name = "Arun";
//        s.age = 20;
//        s.grade = "A";
//        s.displayStudent();
//
//        Teacher t = new Teacher();
//        t.name = "Kumar";
//        t.age = 40;
//        t.subject = "Maths";
//        t.displayTeacher();
//    }
//}



//🔹 Quick Recap
//
//Single Inheritance → One parent → one child.
//
//Multilevel Inheritance → Grandparent → Parent → Child.
//
//Hierarchical Inheritance → One parent → multiple children.