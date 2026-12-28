import java.util.Scanner;
public class MultiplicationTable{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number:");
        int number = input.nextInt();

        System.out.println("Multiplication table of:" + number);

        for(int i = 1; i<=10; i++){

        int result = number * i;

        System.out.println(number + "x" + i + "=" + result);
    }
    input.close();
}
}