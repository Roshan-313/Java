package PassByValue;

public class SquareNum 
{
    static int squareNum(int num)
    {
        return num * num;
    }

    public static  void main(String[] args)
    {
        int number = 9;
        int result = squareNum(number);

        System.out.println(result);
    }

    
}
