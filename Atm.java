import java.util.Scanner;

public class Atm 
{
    public static void main(String [] args)
    {
        Scanner scn = new Scanner(System.in);
        int balance = 10000;
        int correctpin = 3130;

        System.out.println("Enter your pin");
        int pin = scn.nextInt();

        if(pin != correctpin)
        {
            System.out.println("Invalid pin!");
            return;
        }

        while (true)
            {
                    System.out.println("\n===== ATM MENU =====");
                    System.out.println("1. Check Balance");
                    System.out.println("2. Deposit");
                    System.out.println("3. Withdraw");
                    System.out.println("4. Exit"); 

                System.out.println("Enter your choice : ");
                int choice = scn.nextInt();

                switch(choice)
                    {
                        case 1 :
                            System.out.println("Balance : " +balance);
                            break;
                        case 2 :
                            System.out.print("Enter deposit amount: ");
                            int deposit = scn.nextInt();
        
                            if (deposit > 0) {
                                balance = balance + deposit;
                                System.out.println("Deposit successful.");
                                System.out.println("New balance: " + balance);
                            } else {
                                System.out.println("Invalid amount.");
                            }
                            break;
                        case 3 :
                            System.out.println("Enter withdrawal amount : ");
                            int withdraw = scn.nextInt();

                            if (withdraw <= 0) {
                                System.out.println("Invalid amount.");
                            }
                            else if (withdraw > balance) {
                                System.out.println("Insufficient balance.");
                            }
                            else {
                                balance = balance - withdraw;
                                System.out.println("Please collect your cash.");
                                System.out.println("Remaining balance:" +balance);
                            }
                            break;
        
                        case 4:
                            System.out.println("Thank you for using the ATM.");
                            return;
        
                        default:
                            System.out.println("Invalid choice.");

                    }
            }

    }

    
}
