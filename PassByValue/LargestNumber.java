package PassByValue;

public class LargestNumber 
{
    static  int largestNumber(int a , int b , int c)
    {
        if(a > b && a > c)
            return a;
        else if(b > a && b > c)
            return b;
        else
            return c;
    }
    public static void main(String[] args)
    {
        int a = 20 , b = 40 , c = 10;
        int result = largestNumber(a,b,c);

        System.out.println(result);
    }

    
}
