import java.util.Scanner;
public class StudentGradeCalculator{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter your Marks: ");
        int mark = input.nextInt();

        if(mark < 0 || mark>100){
            System.out.println("Invalid Marks");
        }

        else if(mark >=90){
            System.out.println("Grade: A");
        }

        else if(mark >=75){
            System.out.println("Grade: B");
        }
        else if(mark >=50){
            System.out.println("Grade: C");
        }
        else if(mark >=40){
            System.out.println("Grade: D");
        }
        else{
            System.out.println("Grade: Fail");
        }
        input.close();
     
    }
}