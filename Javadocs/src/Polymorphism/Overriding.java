package Polymorphism;




class Animal{
    int noLegs = 4;

    public static void eat(){
        System.out.println("I am eating");
    }

    public static void walk(){
        System.out.println("I am walking");
    }
}

class Dog extends Animal {
    Boolean canBark = true;

    int noLegs = 5;

    public static void eat(){
        System.out.println("Dog is eating");
    }
//
//    public static void walk(){
//        System.out.println("I am walking");
//    }

}

public class Overriding {
    public static void main(String[] args) {
        Animal a = new Animal();
        System.out.println("Legs:"+a.noLegs);
//        System.out.println("Bark:"+a.canBark);
        a.eat();
        a.walk();
        Dog d = new Dog();
        System.out.println("Legs:"+d.noLegs);
        System.out.println("Bark:"+d.canBark);
        d.eat();
        d.walk();

    }
}
