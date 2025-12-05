package Inheritance;

class Animal{
    int noLegs = 4;

    public static void eat(){
        System.out.println("I am eating");
    }

    public static void walk(){
        System.out.println("I am walking");
    }
}

class Dog extends Animal{
    Boolean canBark = true;

}

public class Inheritance {
    public static void main(String[] args) {
        Animal a = new Animal();
        System.out.println("Legs:"+a.noLegs);
        a.eat();
        a.walk();

        Dog d = new Dog();
        System.out.println("Legs"+d.noLegs);
        System.out.println("Dog bark"+d.canBark);
        d.eat();
        d.walk();

    }
}
