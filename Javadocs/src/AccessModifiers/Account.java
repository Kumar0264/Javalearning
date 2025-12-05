package AccessModifiers;

public class Account {
    private String name;
    int rollno;

    public void setValues(String str, int num){
        name = str;
        rollno = num;
    }

    public String getValues(){

        return name;
    }

    public void display(){
        System.out.println(name +" "+rollno);
    }

    public void disp(){
        System.out.println(name);
    }

}

class Main1{
    public static void main(String[] args) {
        Account stu1 = new Account();
        stu1.setValues("Yeeswanth", 2343);
        stu1.display();
//        stu1.disp();
        System.out.println(stu1.rollno);

        Account stu2 = new Account();
//        stu2.name = "Arun";
//        stu2.rollno = 2454;
        stu2.setValues("Arun",2454);
        stu2.display();
//        System.out.println(stu2.name);
        String student = stu2.getValues();
        System.out.println(student);

    }
}
