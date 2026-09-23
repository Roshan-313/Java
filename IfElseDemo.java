import java.util.Scanner;

public class IfElseDemo 
{
    public static void main(String[] args)
    {
        /*Scanner scn = new Scanner(System.in);
        System.out.println("Enter your age : ");
        int age = scn.nextInt();

        System.out.println("Indian Citizenship:True/False");
        boolean Citizen = scn.nextBoolean();*/
        /*if(age >= 18)
        {
            System.out.println("Eligible To Vote");
        }
        else if (age<18 && age>0)
        {
            System.out.println("Not Eligible");
        }
        else
        {
            System.out.println("Invalid");
        }*/

            //nested if-else
        /*if( age >=18)
        {
            if(Citizen)
            {
                System.out.println("Eligible");
            }
             else
            {
                System.out.println("Not Eligible");
            }
        }
        else
        {
            System.out.println("Age is less than 18");
        }*/

        Scanner scn = new Scanner(System.in);
        System.out.println("Day numbers(1-7) ");
        int day = scn.nextInt();

        switch (day) 
        {
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thrusday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
                break;
        
            default:
                System.out.println("Invalid");
                
        }
       /*Scanner scn = new Scanner(System.in);
        System.out.println("Enter your age : ");
        int age = scn.nextInt();
           
        String result = (age >= 18)? "Yes": "No";

        switch (result) 
        {
            case "Yes":
                System.out.println("Eligible");
                break;
            case "No":
                System.out.println("Not Eligible");
                break;
            default:
                System.out.println("Invalid");
                
        }*/

        /*System.out.println("Combine conditions using logical operators");

        int age = 25;
        boolean Citizen = true;

        if(age >= 18 && Citizen)
        {
            System.out.println("Eligible");
        }
        else
        {
            System.out.println("Not Eligible");
        }*/
    }
    
}
