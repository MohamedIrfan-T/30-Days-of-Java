import java.util.Scanner;

public class StudentResultSystem{

    //Method to Calculate Total Marks
    static int CalculateTotal(int a, int b, int c){
        return a + b + c;
    }

    //Method to Calculate Average Marks
    static double CheckAverage(int total){
        return total / 3.0 ;
    }

    //Method to cheak pass or fail
    static boolean checkPass(int a, int b, int c){
        return a >= 35 && b >= 35 && c >= 35;
    }

    //Method to calculate grade
    static String getGrade(double average, boolean passed){

        if(!passed){
            return "F";
        }
        else if(average >= 90){
            return "A";
        }
        else if(average >= 75){
            return "B";
        }
        else if(average >= 60){
            return "C";
        }
        else{
            return "D";
        }
    }

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("===========================");
        System.out.println("Student Result System");
        System.out.println("===========================");

        System.out.println("Enter the number of students:");
        int studentcount = input.nextInt();

        input.nextLine();

        // Loop through every student
        for(int i = 1; i <= studentcount; i++){

            System.out.println("\nStudent" + i);

            System.out.print("Enter Student Name: ");
            String name = input.nextLine();

            System.out.print("Enter English Marks:");
            int english = input.nextInt();

            System.out.print("Enter Maths Marks: ");
            int maths = input.nextInt();

            System.out.print("Enter CS marks: ");
            int cs = input.nextInt();

            input.nextLine();

        //calling every methods

        int total = CalculateTotal(english,maths,cs);
        double average = CheckAverage(total);
        boolean passed = checkPass(english,maths,cs);
        String grade = getGrade(average,passed);

        //Display Report

        System.out.println("\n====== RESULT ======");

        System.out.println("Name: " + name);
        System.out.println("Total: " + total);
        System.out.println("Average: " + average);
        System.out.println("Result: " + (passed ? "pass" : "fail"));
        System.out.println("Grade: " + grade);

        System.out.println("============================");      

    }

    input.close();

    }
}

     


        

    



    
