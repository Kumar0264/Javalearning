package Arrays;


import java.util.Scanner;

public class StudentMarks {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Step 1: Declare an array to store marks of 5 students
        int[] marks = new int[5];

        // Step 2: Input values into the array
        System.out.println("Enter marks of 5 students:");
        for (int i = 0; i < marks.length; i++) {
            marks[i] = sc.nextInt();
        }

        // Step 3: Print all marks
        System.out.println("\nMarks of Students:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i+1) + " : " + marks[i]);
        }

        // Step 4: Calculate sum & average
        int sum = 0;
        for (int i = 0; i < marks.length; i++) {
            sum += marks[i];
        }
        double avg = (double) sum / marks.length;

        System.out.println("\nTotal Marks = " + sum);
        System.out.println("Average Marks = " + avg);

        // Step 5: Find the maximum and minimum marks
        int max = marks[0], min = marks[0];
        for (int i = 1; i < marks.length; i++) {
            if (marks[i] > max) {
                max = marks[i];
            }
            if (marks[i] < min) {
                min = marks[i];
            }
        }

        System.out.println("Highest Mark = " + max);
        System.out.println("Lowest Mark = " + min);

        sc.close();
    }
}
