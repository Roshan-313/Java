package Recursion;

import java.util.Arrays;

public class FibonacciMemo 
{
    public static void main(String[] args)
    {
        int size = 6;
        long result = fibRecursive(size);
        System.out.println("Result = " +result);

        long[] memo = new long[size+1];
        Arrays.fill(memo, -1);
        

        long result1 = fibMemo(size, memo);
        System.out.println("Result = " +result1);

    }

    static int fibRecursive(int n)
    {
        if(n <= 1)
        {
            return n;
        }

        int previous = fibRecursive(n - 1);
        int beforePrevious = fibRecursive(n - 2);
        int result = previous + beforePrevious;
        return result;
    }
    
    private static long fibMemo(int n, long[] memo) {
        if (n <= 1) {
            return n;
        }

        //if we know the result  - return it from memory
        if (memo[n] != -1) {
            return memo[n];                 // solved before: reuse
        }
        long previous = fibMemo(n - 1, memo);
        long beforePrevious = fibMemo(n - 2, memo);
        long result = previous + beforePrevious;
        memo[n] = result;                   // save before returning
        return result;
    }
    
}
