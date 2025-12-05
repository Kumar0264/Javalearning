package Operators;

public class UnaryOperators {
    public static void main(String[] args) {
        int a = 5;
        boolean b = true;
//a +=1; a++
        System.out.println("a: " + a); // 5
        System.out.println("++a: " + (++a)); // pre-increment // 6
        System.out.println("a++: " + (a++)); // post-increment //6     7
        System.out.println("Now a: " + a);  //7

        System.out.println("--a: " + (--a)); // pre-decrement  6
        System.out.println("a--: " + (a--)); // post-decrement 6
        System.out.println("Now a: " + a); //5

        System.out.println("!b: " + (!b));   // logical NOT
    }
}
