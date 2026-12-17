package Recursion;

public class SumOfNnumbers
{
    static int sum = 0;
    static void fun(int n)
    {
        if(n == 0)
        {
            System.out.println(sum);
            return ;
        }
        sum = sum + n;
        fun(n-1);
    }
    public static void main(String[] args)
    {
        fun(10);
    }
    
}
