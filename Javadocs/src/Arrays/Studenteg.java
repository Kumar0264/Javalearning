package Arrays;

import java.util.Scanner;

public class Studenteg {
    public static void main(String[] args) {
        int[] marks = new int[5];
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter 5 integer:");
        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }
        System.out.println("Entered Marks:");
        for (int mark : marks) {
            System.out.println(mark);
        }

        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        System.out.println("Sum of marks:" + sum);

        double avg = 0;
        for (int i = 0; i <= marks.length; i++) {
            avg = (double) sum / marks.length;
        }
        System.out.println("Average of marks:" + avg);

        int max = marks[0];
        for (int i = 0; i < marks.length; i++) {
            if (max < marks[i])
                max = marks[i];
        }
        System.out.println("The Maximum mark is:" + max);

        int min = marks[0];
        for (int i = 0; i < marks.length; i++) {
            if (min > marks[i])
                min = marks[i];
        }
        System.out.println("The minimum mark is:" +min);

    }
}
// Step 1: Declare an array to store marks of 5 students

// Step 2: Input values into the array
// Step 3: Print all marks

// Step 4: Calculate sum & average
// Step 5: Find the maximum and minimum marks

