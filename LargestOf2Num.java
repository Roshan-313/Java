import java.util.Scanner;

public class LargestOf2Num 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter first number");
        int a = scn.nextInt();
        System.out.println("Enter second number");
        int b = scn.nextInt();

        if(a > b)
        {
            System.out.println("a is larger number");
        }
        else
        {
            System.out.println("b is larger number");
        }
    }
    
}
