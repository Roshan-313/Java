package PassByValue;

public class Reverse 
{
    static  int reverseNumber(int num)
    {
        int digit;
        int reverse = 0;

        for(int i = 1 ; i <= 5 ; i++)
        {
            digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        return reverse;

    }
    public static void main(String[] args)
    {
        int number = 73493;
        int result = reverseNumber(number);

        System.out.println(result);
    }
    
}
