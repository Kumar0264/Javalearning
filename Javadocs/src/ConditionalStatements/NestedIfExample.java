package ConditionalStatements;

public class NestedIfExample {
    public static void main(String[] args) {
        int age = 25;
        boolean hasVoterId = true;

        if (age >= 18) {
            if (hasVoterId) {
                System.out.println("You can vote!");
            } else {
                System.out.println("You need a Voter ID to vote.");
            }
        } else {
            System.out.println("You are not eligible to vote.");
        }
    }
}
