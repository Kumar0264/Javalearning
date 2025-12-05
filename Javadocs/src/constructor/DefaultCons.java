package constructor;

class Student3 {
    String name;
    int age;

    // Default constructor
    public Student3(String str, int num) {
        System.out.println("Default Constructor Called");
        name = str;
        age = num;
    }


}

public class DefaultCons {
    public static void main(String[] args) {
        Student3 s1 = new Student3("Alice",25); // Default constructor runs
        System.out.println(s1.name + " " + s1.age);

    }
}
