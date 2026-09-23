import java.util.Scanner;

public class LoginCheck 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter username: ");
        String username = scn.next();
        System.out.println("Enter password:");
        String  password = scn.next();
        if(username.equals("admin") && password.equals("1234"))
        {
            System.out.println("Welcome to login page");
        }
        else
        {
            System.out.println("Invalid username and password");
        }
    }
    
}
