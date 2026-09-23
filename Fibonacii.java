import java.util.Scanner;

public class Fibonacii 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number : ");
        int num = scn.nextInt();
        int F0 = 0;
        int F1 = 1;
        int F2 ;
        for( int i = 1 ; i <= num ; i++)
        {
            System.out.print(" "+F0+" ");

            F2 = F0 + F1;
            F0 = F1;
            F1 = F2;
        }
        scn.close();
    }
    
}
