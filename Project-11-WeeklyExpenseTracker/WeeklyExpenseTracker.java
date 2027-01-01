import java.util.Scanner;
public class WeeklyExpenseTracker{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        // Days of the week.
        String[] Days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};

        // Array to store expenses

        double[] expenses = new double[7];

        double total = 0;

        System.out.println("============================");
        System.out.println("Weekly Expense Tracker");
        System.out.println("============================");

        //collect expenses
        for(int i = 0; i < expenses.length; i++){
            System.out.println("Enter Expenses for "+ Days[i] + ":");
            expenses[i] = input.nextDouble();

            total = total + expenses[i];
        }

        // Find Highest and Lowest Expenses
        double highest = expenses[0];
        double lowest = expenses[0];

        for(int i = 1; i <expenses.length; i++){
            if(expenses[i]  > highest){
                highest = expenses[i];
            }
            if(expenses[i] < lowest){
                lowest = expenses[i];
            }
        }
        //Calculate Average

        double average = total / expenses.length;

        //Display Weekly report

        System.out.println("\n======= WEEKLY REPORT =======");
        for(int i = 0; i< expenses.length; i++){
            System.out.println(Days[i] + ":Rs." + expenses[i]);
        }

        System.out.println("----------------------------------");


        System.out.println("Total Expenses: Rs. " + total);
        System.out.println("Average Expenses: Rs. " + average);
        System.out.println("Highest Expense: Rs. " + highest);
        System.out.println("Lowest Expense: Rs. " + lowest);

        System.out.println("=============================");

        input.close();

    }
}