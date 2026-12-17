package Recursion;

public class Fibonacci2 
{
    public static void main(String[] args)
    {
        System.out.println(printFibonacci(3));
    }
    
    static int printFibonacci(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int previous = printFibonacci(n - 1);
        int beforePrevious = printFibonacci(n - 2);
        int result = previous + beforePrevious;
        return result;
    }
}
