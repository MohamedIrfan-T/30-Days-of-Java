import java.util.Scanner;

public class StudentMarkManagement{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("========================");
        System.out.println("STUDENT MARK ANALYZER");
        System.out.println("========================");

        System.out.print("Enter Number of Student: ");
        int n = input.nextInt();

        int[] marks = new int[n];

        for (int i = 0; i<n ; i++){
            
            System.out.print("Enter the mark of the student " + (i + 1) + " :");
            marks[i] = input.nextInt();
        }
        System.out.println("\n=====STUDENT MARKS=====");

        for (int i = 0;i < n;i++){
            System.out.println("Student " + (i + 1) + " :" + marks[i]);
        }

        int total = 0;
        for(int i =0; i<n; i++){
            total = total + marks[i];
        }

        double average = (double) total/n;

        int highest = marks[0];
        int lowest = marks[0];

        for(int i=1 ;i<n ;i++){
            if(marks[i] > highest){
                highest = marks[i];
            }
            if(marks[i] < lowest){
                lowest = marks[i];
            }
        }

        System.out.println("\n=========================");
        System.out.println("                Final Report");
        System.out.println("============================");

        System.out.println("Total Student: " + n);
        System.out.println("Total Marks: " + total);
        System.out.println("Average Mark:" + average);
        System.out.println("Highest Marks: " + highest);
        System.out.println("Lowest  Marks: " + lowest);

        System.out.println("=========================");

    input.close();

    }
}
