package Programs;

public class ReverseNumber {
    public static void main(String[] args) {
        int num = 548454;
        int reversed = 0;

        while (num != 0) {
            int digit = num % 10;   // get last digit                5 4 3 2 1
            reversed = reversed * 10 + digit; // add to reversed     5 54 543 5432 54321
            num /= 10;  // remove last digit
        }

        System.out.println("Reversed Number: " + reversed);
    }
}
