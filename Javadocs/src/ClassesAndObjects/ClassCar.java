package ClassesAndObjects;
// Defining a class
class Car {
    // Fields (attributes)
    String brand;
    String color;
    int speed;

   public void setValues(String str1, String str2, int num){
        brand = str1;
        color = str2;
        speed = num;
    }

    // Method (behavior)
    void start() {
        System.out.println(brand + " is starting...");
    }

    void accelerate(int increase) {
        speed += increase;
        System.out.println(brand + " is now going at " + speed + " km/h.");
    }

    void stop() {
        System.out.println(brand + " has stopped.");
    }
}

// Main class to run the program
public class ClassCar { /// Main class
    public static void main(String[] args) {
        // Creating objects
        Car car1 = new Car(); // Object 1
        Car car2 = new Car(); // Object 2
car1.setValues("Tesla", "Red",50);
        // Assigning values
//        car1.brand = "Tesla";
//        car1.color = "Red";
//        car1.speed = 50;



        car2.brand = "BMW";
        car2.color = "Black";
        car2.speed = 30;

        // Using methods
        car1.start();
        car1.accelerate(20);
        car1.stop();

        car2.start();
        car2.accelerate(50);
        car2.stop();
    }
}


////Key Points to Remember
///
/// Class = Blueprint / Template.
///
/// Object = Real-world instance.
///
/// Objects have:
///
/// State (fields) → brand, color, speed.
///
/// Behavior (methods) → start(), accelerate(), stop().
///
/// You can create multiple objects from a single class.