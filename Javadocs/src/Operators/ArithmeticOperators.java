package Operators;

public class ArithmeticOperators {
    public static void main(String[] args) {
        int a = 10, b = 3;

        System.out.println("Addition: " + (a + b));      // 13
        System.out.println("Subtraction: " + (a - b));   // 7
        System.out.println("Multiplication: " + (a * b));// 30
        System.out.println("Division: " + (a / b));      // 3
        System.out.println("Modulus: " + (a % b));       // 1


        //Type casting

        int c = 10;
        int d = 4;




//        int e = c/d;        //2
 ///  float g = 10.0 / 4.0
        float g = (float)c/(float)d; //explicit
        System.out.println(g);

// float f = 10 / 4
        float f = c/d; // implicit
//        System.out.println(e); //2
        System.out.println(f); // 2.5

    }
}
