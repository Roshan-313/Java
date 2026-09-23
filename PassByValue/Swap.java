package PassByValue;

public class Swap 
{
    static  Result swapNumber(int x , int y)
    {
        int temp = 0;
        temp = x ;
        x = y;
        y = temp;
        
        Result result = new Result();
        result.x = x;
        result.y = y;

        return  result;



    }

    public static  void  main(String [] args)
    {
        int a = 10;
        int b = 30;

        System.out.println("Before Swapping :");
        System.out.println(a);
        System.out.println(b);


        Result result =  swapNumber(a,b);

        System.out.println("After Swapping :");
        System.out.println(result.x);
        System.out.println(result.y);
    }
    
}
