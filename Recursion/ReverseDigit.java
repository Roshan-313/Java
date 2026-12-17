package Recursion;

public class ReverseDigit 
{
    static int reverse = 0;
    static int digit = 0;
    static void reverseDigits(int num)
    {
        if(num == 0)
        {
            System.out.println(reverse);
            return ;
        }
        digit = num % 10;
        reverse = reverse*10 + digit;
        reverseDigits(num/10);
    }
    public static void main(String[] args)
    {
        reverseDigits(12345);
    }
    
}
