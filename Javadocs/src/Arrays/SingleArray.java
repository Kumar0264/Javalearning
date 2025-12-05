package Arrays;

public class SingleArray {
    public static void main(String[] args) {  // Declare and initialize
    int[] numbers = {10, 20, 30, 40, 50};

    // Access elements
        System.out.println("First element: " + numbers[0]);

    // Loop through array
        System.out.print("All elements: ");
        for (int i = 0; i < numbers.length; i++) {
        System.out.print(numbers[i] + " ");
    }
}
}
