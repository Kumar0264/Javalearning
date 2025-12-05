package Polymorphism;


class Method{
    void display(){
        System.out.println("I am void function");
    }

    void display(int a){
        System.out.println(a);
    }

//    void display(int a, int b){
//
//    }
//    void display(int[] a){
//
//    }


}
public class Polymorphism {
    public static void main(String[] args) {
        Method m1 = new Method();
        m1.display();
        m1.display(6);
    }
}
