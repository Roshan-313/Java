import java.util.Scanner;

public class SimpleCalculator 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter first number :");
        double a = scn.nextDouble();
        System.out.println("Enter operator (+,-,*,/):");
        char operator = scn.next().charAt(0);
        System.out.println("Enter second number");
        double b = scn.nextDouble();
        double result;

        switch(operator)
        {
            case '+':
                result = a + b;
                System.out.println("Result = "+result);
                break;
            
            case '-':
                result = a - b;
                System.out.println("Result = "+result);
                break;
            
            case '*':
                result = a * b;
                System.out.println("Result = "+result);
                break;

            case '/':
                result = a / b;
                System.out.println("Result = "+result);
                break;

            default :
                 System.out.println("Error: Invalid operator entered. ");
                 break;

        }
    }
    
}
