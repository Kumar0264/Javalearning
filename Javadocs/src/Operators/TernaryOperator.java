package Operators;

public class TernaryOperator {
    public static void main(String[] args) {
        int a = 10, b = 20;

        if(a>b){
            System.out.println("Maximum" + a);
        }
        else{
            System.out.println("Maximum" + b);
        }
///  datatype variable name = (condition) ? true : false;
        int max = (a > b) ? a : b;
        System.out.println("Maximum: " + max);
    }
}
