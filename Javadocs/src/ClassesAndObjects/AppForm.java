package ClassesAndObjects;

public class AppForm {

    String name;
    int rollno;

    public void display(){
        System.out.println(name);
        System.out.println(rollno);
    }

    public static void main(String[] args) {
        /// Classname objname = new Classname();
        AppForm obj = new AppForm();
        obj.name = "Yeeswanth P L";
        obj.rollno = 2343;
        obj.display();
    }
}
