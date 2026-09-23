import java.util.Scanner;

public class Radix 
{
    public static void main(String[] args)
    {
        Scanner scn = new Scanner(System.in);
        System.out.println("Enter a number");
        String num  = scn.next(); //"127" --> word
        boolean binary = true;
        boolean octal = true; //assume that the numb is octal
        boolean decimal = true;
        boolean hexadecimal = true;

        for(int i = 0 ; i <= num.length() - 1 ; i++)
        {

            char ch = num.charAt(i);
            if(ch < '0' || ch > '1')
            {
                binary = false;
            }
            if( ch < '0' || ch > '7')
            {
                octal = false;
            }
            if( ch < '0' || ch > '9')
            {
                decimal = false;
            }
            if( (ch < '0' || ch >'9') && (ch <= 'A' || ch >'F') && (ch < 'a' || ch > 'f'))
            {
                hexadecimal = false;
            }
        }

        if(binary)
            {
                System.out.println("yes it is binary number");
            }
        else if(octal)
            {
                System.out.println(" Yes it is octal and radix = 8");
            }
        else if (decimal) 
            {
                System.out.println("Yes it is decimal");                
            }
        else if(hexadecimal)
            {
                System.out.println(" Yes it is hexadecimal");
            }
        else
            {
                System.out.println(" Invalid Input given ");
            }
            scn.close();

    }
    
}
