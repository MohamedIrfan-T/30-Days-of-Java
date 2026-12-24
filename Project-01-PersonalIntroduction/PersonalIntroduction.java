import java.util.Scanner;

public class PersonalIntroduction{
    public static void main(String[] args){

        Scanner input = new Scanner(System.in);

        System.out.print("Enter Your name:");
        String name = input.nextLine();

        System.out.print("Enter your age:");
        int age = input.nextInt();
        input.nextLine();
        
        System.out.print("Enter Your dream carrier:");
        String carrier = input.nextLine();

        System.out.println("\n---- MY INTRODUCTION----");

        System.out.println("My name is"+ name);
        System.out.println("My age is"+ age);
        System.out.println("My dream carrier is"+carrier);
        
        System.out.println("I am working hard to achieve my dreams");

        input.close();
        
        
    }
}