package AccessModifiers;
public class Car {
    public String brand = "Tesla"; // public variable

    public void displayBrand() {   // public method
        System.out.println("Brand: " + brand);
    }
}

class Main {
    public static void main(String[] args) {
        Car c = new Car();
        System.out.println(c.brand); // accessible
        c.displayBrand();            // accessible
    }
}
