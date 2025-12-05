package constructor;

class ParameterizedConstructor {
    String Brand, Model, Name;
    int year, age, marks;

    public ParameterizedConstructor() {
        Brand = "Maclaren";
        Model = "Z5";
        year = 1975;
    }

    public ParameterizedConstructor(String Brand, String Model) {
        this.Brand = Brand;
        this.Model = Model;
        year = 1965;
    }

    public ParameterizedConstructor(String Brand, String Model, int year) {
        this.Brand = Brand;
        this.Model = Model;
        this.year = year;
    }

    public void display() {
        System.out.println("BRAND:" + Brand + "\n" + "MODEL:" + Model + "\n" + "YEAR:" + year);
    }
}
class student {

    String Name;
    int age, marks;

    public student() {
        Name = "Navin";
        age = 21;
        marks = 97;
    }

    public student(String Name) {
        this(Name, 22, 89);
    }

    public student(int age, int marks) {
        this("Kumar", age, marks);
    }

    public student(String Name, int age, int marks) {
        this.Name = Name;
        this.age = age;
        this.marks = marks;
    }

    public void display() {
        System.out.println("NAME: " + Name + "\n" + "AGE: " + age + "\n" + "MARKS: " + marks);
    }
}
public class Main3 {
        public static void main(String[] args) {


            ParameterizedConstructor car1 = new ParameterizedConstructor();
            ParameterizedConstructor car2 = new ParameterizedConstructor("Ferari", "F6");
            ParameterizedConstructor car3 = new ParameterizedConstructor("Apex Gp", "X25", 1973);

            car1.display();
            car2.display();
            car3.display();

            student s1 = new student();
            student s2 = new student("Navin kumar");
            student s3 = new student(23, 98);
            student s4 = new student("Miles", 28, 69);

            s1.display();
            s2.display();
            s3.display();
            s4.display();
        }
    }


/*### 🔹 Task 3: `Car` Class (Constructor Overloading)

* Fields: `brand`, `model`, `year`.
        * Provide:

        * A constructor with no parameters (default values).
        * A constructor with brand & model.
  * A constructor with all 3 fields.
* In `main()`, create objects using all three constructors.

        ---*/