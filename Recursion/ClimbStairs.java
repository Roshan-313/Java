package Recursion;

public class ClimbStairs 
{
    public static void main(String[] args)
    {
        System.out.println(climbStairs(4));
    }

    static int climbStairs(int n)
    {
        if(n <= 1)
        {
            return 1;
        }

        int first = climbStairs(n - 1);
        int second = climbStairs(n - 2);
        int result = first + second;
        return result;
    }
    
}
