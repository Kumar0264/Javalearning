package ClassesAndObjects;

 class AppForm1 {
    String name;
    int rollno;

    public void display() {
        System.out.println(name);
        System.out.println(rollno);
    }

    public void setValues(String str, int num) {
        name = str;
        rollno = num;
    }

}
public class Main{

        public static void main(String[] args) {
            /// Classname objname = new Classname();
            AppForm1 obj = new AppForm1();
//            obj.name = "Yeeswanth P L";
//            obj.rollno = 2343;
            obj.setValues("Yeeswanth", 2343);
            obj.display();

            AppForm1 obj2 = new AppForm1();
//            obj2.name = "Arun";
//            obj2.rollno = 2454;
            obj2.setValues("Arun ", 2458);
            obj2.display();
        }
    }


