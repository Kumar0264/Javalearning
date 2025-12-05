package constructor;

public class Student6 {

    String name1;
    int age1,marks1;

    public Student6(){
        this("ArunKumar",45,87);
    }

    public Student6(String name1){
        this(name1,18,54);
    }
    public Student6(String name1, int age1){
        this(name1,age1,54);

    }

    public Student6(String name1, int age1, int marks1){
        this.name1 = name1;
        this.age1 = age1;
        this.marks1 = marks1;
    }

    public void display(){
        System.out.println(name1 + " "+ age1+ " "+ marks1);
    }

}

class Main4{
    public static void main(String[] args) {
        Student6 s5 = new Student6();
        Student6 s6 = new Student6("Arun");
        Student6 s7 = new Student6("Ariya",15,124);
        Student6 s8 = new Student6("Ariya",12);


        s5.display();
        s6.display();
        s7.display();
        s8.display();


    }
}

//What is Constructor Chaining?
//
//Constructor chaining means one constructor calls another constructor in the same class (or in the parent class) so that common initialization logic is reused instead of writing it multiple times.
//
//In Java, you can do this using:
//
//this(...) → to call another constructor within the same class.
//
//super(...) → to call the parent class constructor.






/*
* ### 🔹 Task 4: `Student` with `this()` Constructor Chaining

* Fields: `name`, `age`, `marks`.
* Use constructor **chaining** with `this()`:

  * `Student()` → sets default.
  * `Student(String name)` → calls default, sets name.
  * `Student(String name, int age, int marks)` → calls above constructor, sets all.
* In `main()`, create students with different constructors.

---*/