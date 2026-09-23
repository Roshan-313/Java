import java.util.Scanner;

public class WhileDemo
{
    public static  void main( String[] args)
    {
        Scanner scn = new Scanner(System.in);
        //System.out.println("Enter a number : ");
        //int  num = scn.nextInt();
        //  while (num > 0) {
        //     int digit = num % 10;
        //     num = num / 10;
        //     System.out.println(digit);      
        //  }
        //  System.out.println(num);
        //  System.out.println("Loops ends if num = 0");


        // count of digits
        // int count = 0;
        // while(num > 0)
        // {
        //     //int digit = num % 10;//digit = 1
        //     num = num / 10;//num = 5432
        //     count++;//count = 1
            
        // }
        // System.out.println("the count is equal to : "+count);
        //  scn.close();

        // Reverse a number

        // while(num > 0)
        // {
        //     int digit = num % 10;
        //     System.out.print(" "+ digit);
        //     num = num / 10;
        // }

        // int temp =  num;
        // int reverse = 0;
        // int digit = 0;
        // while(num > 0)
        // {

        //   digit = num % 10;
        //   reverse = reverse * 10 + digit;
        //   num = num / 10;
        //   //temp = num;
        // }
        // if(temp == reverse)
        // {
        //     System.out.println("Palindrome.");
        // }
        // else
        // {
        //     System.out.println("Not a Palindrome");
        // }


        //stop number 5
        // for ( int i = 1 ; i <= num ; i++ )
        // {
        //     if(i == 5)
        //         break;
        //         System.out.println(i);
        // }


        // stop at M

        // for( int i = 65 ; i <= 90 ; i++ )
        // {
        //     if ( i == 77)
        //         break;
        //     //continue;
        //     System.out.println((char)i);
        // }

        //print number until u find 7

        // int i = 1;
        // while(i <= 10)
        // {
        //     System.out.println(i);
        //     if(i == 7)
        //         break;
        //     i++;
        // }

        // for( int i = 1 ; i <= 10 ; i++)
        // {
        //     System.out.println(i);
        //     if(i == 7)
        //         break;
        // }

        // int i = 1;
        // do
        // {
        //     System.out.println(i);
        //     if(i == 7)
        //         break;
        //     i++;
        // }
        // while(i <= 10);

        // for(int i = 1 ; i <= 20 ; i++)
        // {
        //     if(i % 2 != 0)
        //         continue;
        //     System.out.println(i);
        // }


        // doubt
        // int i = 1;
        // while (i <= 20) 
        // {
        //     if(i%2 != 0 )
        //     {
        //         continue;
        //         //i++;
        //     }
        //     System.out.println(i);
        //     i++;

        // int i = 1;
        // do
        // {
        //     if(i % 2 != 0)
        //     {
        //         continue;
        //     }
        //     System.out.println(i);
        //     i++;
        // }while(i <= 20);

        for( int i = 1 ; i <= 5 ; i++)
        {
           for( int j = 1 ; j <= 5 ; j++)
           {
             System.out.print(" * ");
           }
           System.out.println();
        }
            
        // }
        scn.close();
    }
    
}
