
import java.util.Scanner;

public class NumberSearchToolkit {

    // Method to find the first occurrence
    static int findNumber(int[] numbers, int target) {

        for (int i = 0; i < numbers.length; i++) {

            if (numbers[i] == target) {
                return i;
            }
        }

        return -1;
    }

    // Method to count occurrences
    static int countOccurrence(int[] numbers, int target) {

        int count = 0;

        for (int number : numbers) {
            if (number == target) {
                count++;
            }
        }

        return count;
    }

    // Method to display numbers in reverse
    static void displayReverse(int[] numbers) {

        for (int i = numbers.length - 1; i >= 0; i--) {
            System.out.print(numbers[i] + " ");
        }

        System.out.println();
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("==============================");
        System.out.println("Number Search Toolkit");
        System.out.println("==============================");

        System.out.print("How many numbers do you want to enter: ");
        int size = input.nextInt();

        if (size <= 0) {

            System.out.println("Invalid size. Please enter a positive number.");

        } else {

            int[] numbers = new int[size];

            // Getting numbers from user
            for (int i = 0; i < size; i++) {

                System.out.print("Enter Number " + (i + 1) + ": ");
                numbers[i] = input.nextInt();
            }

            // Display all numbers
            System.out.println("\nYour Numbers:");

            for (int number : numbers) {
                System.out.print(number + " ");
            }

            // Search for a number
            System.out.print("\n\nEnter a number to search: ");
            int target = input.nextInt();

            int position = findNumber(numbers, target);

            int count = countOccurrence(numbers, target);

            if (position != -1) {

                System.out.println("Number Found!");
                System.out.println("First Index: " + position);
                System.out.println("Occurrence: " + count);

            } else {

                System.out.println("Number not found!");
            }

            // Display reverse order
            System.out.println("\nNumbers in Reverse Order:");

            displayReverse(numbers);
        }

        System.out.println("\nThank you for using Number Search Toolkit!");

        input.close();
    }
}
