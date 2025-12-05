package Arrays;

public class Array {
    public static void main(String[] args) {
        //datatype[] arrayName = new datatype[size];
        int[] arr1 = new int[5];   // declaration + memory allocation
        arr1[0] = 10;              // assigning values
        arr1[1] = 20;
        arr1[2] = 30;

        System.out.println(arr1[0]);  // output: 10
        System.out.println(arr1[4]); // op: 0


        // Another way to initialize the elements
        String[] fruits = {"Apple", "Banana", "Mango", "Orange"};

        for (String val : fruits){
            System.out.println(val);
        }

        for (int i = 0; i < fruits.length; i++) {
            System.out.println(fruits[i]);

        }

//sum of numbers in array

        int[] numbers = {10, 20, 30, 40, 50};
        int sum = 0;

        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }

        System.out.println("Sum = " + sum);

// Max in the array
        int[] arr = {5, 12, 7, 25, 18};
        int max = arr[0]; // assume first element is max

        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }

        System.out.println("Maximum = " + max);



    }
}
