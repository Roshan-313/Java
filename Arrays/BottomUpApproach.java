package Arrays;
public class BottomUpApproach{
    public static void main(String[] args) 
    {
        System.out.println(fib(5));
        System.out.println(climbStairs(5));

    }

    static long fib(int n)
    {
        long arr[] = new long[n+1];
        arr[0] = 0;
        arr[1] = 1;

        for(int i = 2; i < arr.length; i++)
        {
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[n];
    }

    static int climbStairs(int n)
    {
        int []arr = new int[n+1];
        arr[0] = 1;
        arr[1] = 1;

        for(int i = 2; i < arr.length; i++)
        {
            arr[i] = arr[i-1] + arr[i-2];
        }

        return arr[n];
    }

}