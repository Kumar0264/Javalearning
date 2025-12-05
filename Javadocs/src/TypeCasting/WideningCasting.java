package TypeCasting;
//Implicit casting
public class WideningCasting {
    public static void main(String[] args) {
        int a = 10;
        double d = a;   // int automatically converted to double

        System.out.println("Integer: " + a);
        System.out.println("Double (after widening): " + d);
    }
}
