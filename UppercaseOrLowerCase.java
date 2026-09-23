import java.util.Scanner;

public class UppercaseOrLowerCase 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a character:");
        char ch = scn.next().charAt(0);
        if(ch >= 65 && ch <=90)
        {
            System.out.println("UpperCase");
        }
        else
        {
            System.out.println("LowerCase");
        }
       /*char ch = 'A';
       if(ch >= 65 && ch <= 90)
       {
        System.out.println("UpperCase");
       }  */  
    }
    
}
