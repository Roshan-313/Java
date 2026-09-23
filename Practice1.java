import java.util.*;
public class Practice1 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number :");
        int num = scn.nextInt();

        // even or odd
        for(int i = 1 ; i <= num ; i++)
        {
            //System.out.println(i);
            if( i%2 == 0)
            {
                System.out.println("it is even number :" +i);
            }
            else
            {
                System.out.println("it is odd number :" +i);
            }
        }

        // sum of n numbers
        int sum = 0;
        int j = 1;
        while(j <= num)
        {
            sum = sum + j;
            j++;
        }
        System.out.println("The sum of n number :15 "+sum);

        // factorial numbers
        int fact = 1;
        for(int f = 1 ; f <= num ; f++)
        {
            fact = fact * f;
        }
        System.out.println("The factorial of number :" +fact);

        //Reverse a number
        int Reverse = 0;
        int digit;
        int temp = 0;
        //int number = 0;
        while(num > 0)
        {
            digit = num % 10 ;
            Reverse = Reverse * 10 + digit;
            num = num / 10;
            temp = num;
        }
        System.out.println("The Reverse of a number : "+Reverse);
        if( temp == num)
        {
            System.out.println("Palindrome");
        }
        else
        {
            System.out.println("Not a Palindrome");
        }
        scn.close();
    }
    
}
