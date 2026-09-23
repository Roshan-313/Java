import java.util.Scanner;

public class ScholarshipEligibity 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter your Marks :");
        int marks = scn.nextInt();
        System.out.println("Enter your annual family income :");
        long income = scn.nextInt();

        if (marks < 0 || marks > 100 || income < 0) 
        {
            System.out.println("Invalid input data entered.");
        }
        else if( marks >= 65 && income <= 250000)
        {
            System.out.println("Your Are Eligible For Scholarship.");
        }
        else
        {
            System.out.println("Your Are Not Eligible For Scholarship.");
        }
        scn.close();
    }
    
}
