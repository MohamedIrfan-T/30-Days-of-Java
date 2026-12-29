import java.util.Scanner;
public class StarPatternGenerator{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.println("Enter the number of rows:");
        int rows = input.nextInt();

        if(rows <= 0){
            System.out.println("please, Enter a positive number");
        }
        else{
            for(int i = 1;i <= rows; i++){
                for(int j =1;j <= i; j++){
                    System.out.print("* ");
                }
                System.out.println();
            }
        }
        input.close();
    }
}