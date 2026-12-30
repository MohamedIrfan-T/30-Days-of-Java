
import java.util.Scanner;

public class StudentMarksAnalyzer {

    // Method to calculate total marks
    static int calculateTotal(int a, int b, int c) {
        return a + b + c;
    }

    // Method to calculate average
    static double calculateAverage(int total) {
        return total / 3.0;
    }

    // Method to check pass or fail
    static boolean checkPass(int a, int b, int c) {
        return a >= 35 && b >= 35 && c >= 35;
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("================================");
        System.out.println("     STUDENT MARKS ANALYZER");
        System.out.println("================================");

        // Get student details
        System.out.print("Enter Student Name: ");
        String name = input.nextLine();

        System.out.print("Enter English Marks: ");
        int english = input.nextInt();

        System.out.print("Enter Maths Marks: ");
        int maths = input.nextInt();

        System.out.print("Enter Computer Science Marks: ");
        int computer = input.nextInt();

        // Calculate total and average
        int total = calculateTotal(english, maths, computer);
        double average = calculateAverage(total);

        // Check result
        boolean passed = checkPass(english, maths, computer);

        // Display student report
        System.out.println("\n================================");
        System.out.println("       STUDENT REPORT");
        System.out.println("================================");

        System.out.println("Student Name      : " + name);
        System.out.println("English Marks     : " + english);
        System.out.println("Maths Marks       : " + maths);
        System.out.println("Computer Science  : " + computer);

        System.out.println("--------------------------------");
        System.out.println("Total Marks       : " + total);
        System.out.println("Average           : " + average);
        System.out.println("Result            : " + (passed ? "PASS" : "FAIL"));
        System.out.println("================================");

        input.close();
    }
}
