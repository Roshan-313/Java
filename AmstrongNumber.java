import java.util.Scanner;

public class AmstrongNumber
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);

        System.out.println("Enter a number :");
        int num = scn.nextInt();

        int temp = num;
        int sum = 0;
        int digit;

        while(num > 0)
        {
            digit = num % 10;

            sum = sum + digit * digit * digit;

            num = num / 10;
        }

        if(sum == temp)
        {
            System.out.println("Yes it is a Armstrong Number.");
        }
        else
        {
            System.out.println("Not an Armstrong Number.");
        }

        scn.close();
    }
}