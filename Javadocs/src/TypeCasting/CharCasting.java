package TypeCasting;

public class CharCasting {
    public static void main(String[] args) {
        char c = 'A';
        int ascii = c;   // widening char → int
        System.out.println("Char: " + c);
        System.out.println("ASCII value: " + ascii);

        int num = 66;
        char letter = (char) num;  // narrowing int → char
        System.out.println("Integer: " + num);
        System.out.println("Char (from ASCII): " + letter);
    }
}
