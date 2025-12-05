import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        System.out.println("Welcome to java class");

        Scanner sc = new Scanner(System.in);

        // Integer input

        System.out.print("Enter an integer: ");
        int a = sc.nextInt();
        System.out.println("You entered integer: " + a);

        // Float input
        System.out.print("Enter a float: ");
        float floatValue = sc.nextFloat();
        System.out.println("You entered float: " + floatValue);

        // Double input
        System.out.print("Enter a double: ");
        double doubleValue = sc.nextDouble();
        System.out.println("You entered double: " + doubleValue);

        // Long input
        System.out.print("Enter a long: ");
        long longValue = sc.nextLong();
        System.out.println("You entered long: " + longValue);

        // Boolean input
        System.out.print("Enter true/false: ");
        boolean boolValue = sc.nextBoolean();
        System.out.println("You entered boolean: " + boolValue);

        // String input (single word)
        System.out.print("Enter a single word: ");
        String word = sc.next();
        System.out.println("You entered word: " + word);

        // String input (full line)
        sc.nextLine(); // to consume the leftover newline
        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();
        System.out.println("You entered sentence: " + sentence);

        sc.close();


    }
}
