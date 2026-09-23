package PassByValue;

public class IncreaseNum 
{
    static  int increaseNum(int number)
    {
        return number + 10;

    }
    public static  void main(String[] args)
    {
        int number = 50;
        int result = increaseNum(number);

        System.out.println(result);
    }
    
}
