package TypeCasting;
//Explicit Casting
public class NarrowingCasting {
    public static void main(String[] args) {
        double d = 9.78;
        int a = (int) d;   // manual casting

        System.out.println("Double: " + d);
        System.out.println("Integer (after narrowing): " + a);
    }
}
