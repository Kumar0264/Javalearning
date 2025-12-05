package DataTypes;

public class Datatypes {
    public static void main(String[] args) {

        // 1. byte → 1 byte (8 bits), range: -128 to 127
        byte b = 100;
        System.out.println("byte: " + b);

        // 2. short → 2 bytes (16 bits), range: -32,768 to 32,767
        short s = 32000;
        System.out.println("short: " + s);

        // 3. int → 4 bytes (32 bits), range: -2,147,483,648 to 2,147,483,647
        int i = 100000;
        System.out.println("int: " + i);

        // 4. long → 8 bytes (64 bits), range: -9,223,372,036,854,775,808 to 9,223,372,036,854,775,807
        long l = 12345678900L;  // 'L' at the end for long literal
        System.out.println("long: " + l);

        // 5. float → 4 bytes (32 bits), ~6-7 decimal digits precision
        float f = 3.14f;  // 'f' at the end for float literal
        System.out.println("float: " + f);

        // 6. double → 8 bytes (64 bits), ~15-16 decimal digits precision
        double d = 3.141592653589793;
        System.out.println("double: " + d);

        // 7. char → 2 bytes (16 bits, Unicode), range: 0 to 65,535
        char c = 'A';
        System.out.println("char: " + c);

        // 8. boolean → JVM uses 1 byte internally, values: true / false
        boolean isJavaFun = true;
        System.out.println("boolean: " + isJavaFun);




        // Non-primitive example (not counted in 8 primitives):
        String str = "Hello Java!";
        System.out.println("String: " + str);
    }
}
