package DataTypes;

import java.awt.*;
import java.util.Date;

public class NonprimitiveDatatypes {
    public static void main(String[] args) {

        // 1. String → sequence of characters (class in java.lang)
        String name = "Yeeswanth";
        System.out.println("String: " + name.toUpperCase());  // example method

        // 2. Array → collection of same type values
        int[] numbers = {10, 20, 30, 40, 50};
        System.out.println("Array element [0]: " + numbers[0]);
        System.out.println("Array length: " + numbers.length);

        // 3. Class & Object → blueprint and instance
        Person p1 = new Person("John", 25);
        p1.displayInfo();

        // 4. Interface → defines abstract behavior (example below)
        Animal dog = new Dog();
        dog.sound();

        // 5. Enum → collection of constants
        Day today = Day.MONDAY;
        System.out.println("Enum: " + today);

        Date today1 = new Date();
        System.out.println(today1);

///diff b/w pri and ref types
        int a = 10;
        int b = a;
        a = 5;
        System.out.println(a+ " " +b); //seperate memory location

        Point p = new Point(5,7);
        Point p2 = p;
        System.out.println(p2);

        p.x = 7;

        System.out.println(p);
        System.out.println(p2); // both are changed points the address

    }
}

// Example class
class Person {
    String name;
    int age;

    // Constructor
    Person(String n, int a) {
        name = n;
        age = a;
    }

    void displayInfo() {
        System.out.println("Person: " + name + ", Age: " + age);
    }
}

// Example interface
interface Animal {
    void sound(); // abstract method
}

class Dog implements Animal {
    public void sound() {
        System.out.println("Dog says: Woof!");
    }
}

// Example enum
enum Day {
    MONDAY, TUESDAY, WEDNESDAY, THURSDAY, FRIDAY, SATURDAY, SUNDAY
}
