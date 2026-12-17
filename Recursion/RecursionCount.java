package Recursion;

public class RecursionCount 
{
    static int count = 0;
    static void fun(int n)
    {
       
        if(n == 0)
        {
            System.out.println(count);
            return ;
        }
        count++;
        fun(n-1);
    }
    public static void main(String[] args)
    {
        fun(5);
    }
    
}
