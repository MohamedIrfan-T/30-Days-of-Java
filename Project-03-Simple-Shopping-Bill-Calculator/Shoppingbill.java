import java.util.Scanner;
public class Shoppingbill{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter Notebook Quantity:");
        int notebooks = input.nextInt();

        System.out.println("ENter pens Quantity:");
        int pens = input.nextInt();

        int notebookPrice = 50;
        int penPrice = 10;

        int notebookTotal = notebooks * notebookPrice;
        int penTotal = pens * penPrice;

        int total = notebookTotal + penTotal;

        double discount = total * 0.10;

        double finalAmount = total - discount;

        System.out.println("\n=====Shopping Bill=====");

        System.out.println("Notebook Total:" + notebookTotal);
        System.out.println("Pen Total:" + penTotal);
        System.out.println("Total:" + total);
        System.out.println("Discount:" + discount);
        System.out.println("Final Amount:" + finalAmount);
    }
}
