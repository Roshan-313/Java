package Recursion;

public class SumOfDigits 
{
    static int sum = 0;
    static int digit = 0;
    static int sumOfDigits(int num)
    {
        if(num == 0)
        {
           // System.out.println(sum);
            return 0;
        }
        // digit = num % 10;
        // sum = sum + digit;
        
        //sumOfDigits(num/10);
        return (num % 10) + (sumOfDigits(num/10));
        
        


    }
    public static void main(String[] args)
    {
        System.out.println(sumOfDigits(12345));
    }
    
}
