package TypeCasting;

public class StringCasting {
    public static void main(String[] args) {
        // String → int
        String str = "100";
        int num = Integer.parseInt(str);
        System.out.println("String to int: " + num);

        // int → String
        int x = 200;
        String s = String.valueOf(x);
        System.out.println("Int to String: " + s);

        // String → double
        String piStr = "3.14";
        double pi = Double.parseDouble(piStr);
        System.out.println("String to double: " + pi);
    }
}
