package Methods;

public class MethodsParameter {
    // method with parameters
    public static void add(int a, int b) {
        int sum = a + b;
        System.out.println("Sum: " + sum);
    }

    public static void main(String[] args) {
        add(10, 20);
        add(50,80);// calling with arguments
        add(5, 15);
    }
}
