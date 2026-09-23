import java.util.Scanner;

public class ForWhileDoWhile 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter Starting range :");
        int n = scn.nextInt();
        // System.out.println("Enter Ending range :");
        // int end = scn.nextInt();

        //int i = 1;
        // int p = 1;
        // power of 2 upto 64
        int p = 1;

        for(int i = 1; i <= n; i++)
        {
            p = p * 2;
            System.out.println(p);
        }
        // System.out.println(p);

        // int i = 1;
        // while( i <= end)
        // {
        //     System.out.println(i*i);
        //     i++;
        // }

        // int i = 2;
        // do 
        // {
        //     System.out.println(i*i);
        //     i++;
        // }  
        // while(i <= end);

        // Multiplication table

        // for(int i = 1 ; i <= 10 ; i++)
        // {
        //     System.out.println(" 8  x " + i + " = " + (i*8));
        // }

        // Scanner scn = new Scanner(System.in);
        // System.out.println("Enter starting range :");
        // int n = scn.nextInt();
       // System.out.println("Enter ending range:")
        // int i = 1;
        // while(i <= 10)
        // {
        //     System.out.println( n + " X "  + i + " = " + (n*i));
        //     i++;
        // }

        // int i = 1;
        // do
        // {
        //     System.out.println( n + " X "  + i + " = " + (n*i));
        //     i++;
        // }
        // while(i <= 10);


        // Decrement a number by 10

        // for(int i = n ; i >= 10 ; i -= 10)
        // {
        //     System.out.println(i);
        // }

        // int i = n;
        // while(i >= 10)
        // {
        //     System.out.println(i);
        //     i -= 10;
        // }

        // int i = n;
        // do
        // {
        //     int s = i - 10;
        //     System.out.println(i);
        //     i -= 10;

        // }
        // while(i >= 10);


    scn.close();
        
 }
    
}
