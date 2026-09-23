import java.util.Scanner;

public class AgeCategory 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter your age :");
        int age = scn.nextInt();

        if (age < 0)
        {
            System.out.println("Invalid age entered");
        }
        else if( age <= 12)
        {
            System.out.println("your are a child.");
        }
        else if(  age <= 19 )
        {
            System.out.println("your are a teenager.");
        }
        else if( age <= 59)
        {
            System.out.println("your are a adult.");
        }
        else
        {
            System.out.println("your are a senior citizen.");
        }
        scn.close();
    }
    

}
