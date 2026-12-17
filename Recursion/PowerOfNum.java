package Recursion;

public class PowerOfNum 
{
    static  int result = 1;
    static void power(int base , int exponent)
    {
        if(exponent == 0)
        {
            System.out.println(result);
            return ;
        }
        result = result * base;
        power(base,exponent-1);
    }
    public static void main(String[] args)
    {
        power(2,8 );    
    }
    
}
