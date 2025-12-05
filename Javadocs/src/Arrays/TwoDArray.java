package Arrays;

public class TwoDArray {
    public static void main(String[] args) {

        /// Another way to declare
//        int[][] array1 = new int[3][3];   // row then col


        // Declare 2D array
        int[][] matrix = {
                {1, 2, 3 ,4 },
                {4, 5, 6},
                {7, 8, 9},
        };

        // Access element at row 1, column 2
        System.out.println("Element at [1][2]: " + matrix[1][2]); // 6

        // Print all elements
        System.out.println("Matrix elements:");
        System.out.println(matrix.length);
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {
                System.out.print(matrix[i][j] + " ");
            }
            System.out.println();
        }
    }
}


// Good catch 👀
//
//There’s an **important difference** between these two:
//
//### ✅ Correct one (you wrote first):
//
//```java
//for (int i = 0; i < matrix.length; i++) {
//    for (int j = 0; j < matrix[i].length; j++) {
//        System.out.print(matrix[i][j] + " ");
//    }
//    System.out.println();
//}
//```
//
//👉 Here, `matrix[i].length` ensures you go through **all the columns of the current row**.
//This is especially important in **jagged arrays** (rows of different lengths).
//
//---
//
//### ❌ Potential problem (second one):
//
//```java
//for (int i = 0; i < matrix.length; i++) {
//    for (int j = 0; j < matrix.length; j++) {  // <-- Wrong
//        System.out.print(matrix[i][j] + " ");
//    }
//    System.out.println();
//}
//```
//
//👉 This assumes the array is always **square** (same number of rows and columns).
//
//* If `matrix` is `3x3`, it works fine.
//* But if it’s `3x2`, it will throw an **`ArrayIndexOutOfBoundsException`** because column count (2) < row count (3).
//
//---
//
//✅ **Rule of thumb:**
//
//* Always use `matrix[i].length` for the **inner loop** (columns).
//* Use `matrix.length` only for the **outer loop** (rows).
//
//---
//
//Do you want me to also show with a **jagged array example** so you can see why `matrix[i].length` is important?