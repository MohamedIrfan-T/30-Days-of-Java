import java.util.Scanner;

    public class ATMMenuSystem{
        public static void main(String[] args){

            Scanner input = new Scanner(System.in);

            double balance = 5000;

            System.out.println("====Welcome to ATM====");

            System.out.println("1. Check balance");
            System.out.println("2. Deposite Amount");
            System.out.println("3. Withdrawal Amount");
            System.out.println("4. Exit");

            int choice =input.nextInt();

            switch(choice){

                case 1:
                    System.out.println("Your Balance Is:" + balance);
                break;

                case 2:
                    System.out.println("Enter your Deposite Amount:");
                    double deposite = input.nextDouble();

                    if(deposite>0){
                        balance += deposite;
                        System.out.println("Deposite Successfully!");
                        System.out.println("New Balance:" + balance);
                    }else{
                        System.out.println("Invalid Deposite Amount");
                    }
                break;

                case 3:
                    System.out.println("Enter Withdrawal Amount:");
                    double withdrawal = input.nextDouble();

                    if(withdrawal > 0 && withdrawal <= balance){
                        balance -= withdrawal;
                        System.out.println("Withdrawal Successfully");
                        System.out.println("New Balance:" + balance);
                    }
                    else{
                        System.out.println("Invalid amount Or Insufficient balance");
                    }
                break;

                case 4:
                    System.out.println("Thanks for visirting out ATM");
                break;

                default:
                    System.out.println("Invalid Choice");
                }
        input.close();
    }
}