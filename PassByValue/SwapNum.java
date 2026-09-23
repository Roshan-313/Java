package PassByValue;

public class SwapNum 
{
    static Result swapNumber(int x , int y)
    {
        x = x + y;
        y = x - y;
        x = x - y;

        Result result = new Result();
        result.x = x;
        result.y = y;

        return result;

    }
    public static  void main(String[] args)
    {
        int a = 20, b = 50;
        Result result = swapNumber(a,b);


        System.out.println("After Swapping :");
        System.out.println(result.x);
        System.out.println(result.y);
    }
    
}
