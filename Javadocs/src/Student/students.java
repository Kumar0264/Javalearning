package Student;

public class students {
    private String name;
    private int age, marks;
    public void setvalues(String str, int num1, int num2){
        name = str;
        age = num1;
        marks = num2;
    }
    public String getname(){
        return name;
    }
    public int getage(){
        return age;
    }
    public int getmarks(){
        return marks;
    }
}
    class main{
        public static void main(String[] args) {
            students stu1 = new students();
            students stu2 = new students();
            stu1.setvalues("Navin", 22, 96);
            stu2.setvalues("kumar", 21, 86);
            System.out.println(stu1.getname());
            System.out.println(stu1.getage());
            System.out.println(stu1.getmarks());
            System.out.println(stu2.getname());
            System.out.println(stu2.getage());
            System.out.println(stu2.getmarks());
        }
    }


///Task 1: Student Class
///
/// Create a Student class with:
///
/// private fields: name, age, marks
///
/// public methods to set and get values.
///
/// In main(), create 2 students, set their details, and print them.
///
/// 👉 Interview Tip: This tests encapsulation.