package Recursion;

public class Fibonacci 
{
    public static void main(String[] args)
    {
        int num = 10;
        for(int i = 0; i < num; i++)
        {
            System.out.println(printFibonacciSeries(i) + " ");
        }
    }

    public static int printFibonacciSeries(int num)
    {
        if(num <= 1)
        {
            return num;
        }

        return printFibonacciSeries(num - 1) + printFibonacciSeries(num - 2);
        
    }
    
}
