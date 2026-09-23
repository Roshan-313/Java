import java.util.Scanner;

public class StringDemo 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter day:");
        String day = scn.next();
       // String day = "Sunday";
        if(day.equals("Sunday") && day.equals("Saturday"))
        {
            System.out.println("Holiday");
        }
        else
        {
            System.out.println("No Holiday");
        }
    }
    
}
