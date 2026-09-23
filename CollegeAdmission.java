import java.util.Scanner;

public class CollegeAdmission 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter marks of the Student: ");
        int marks = scn.nextInt();
        System.out.println("exampassed:true/false");
        boolean exampassed = scn.nextBoolean();
        
        if(marks >= 85 && exampassed)
        {
            System.out.println("Eligible for admission");
        }
        else
        {
            System.out.println("Not Eligible for admission");
        }
    }
    
}
