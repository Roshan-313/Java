package PassByValue;

public class Cube 
{
    static  int cubeNumber(int number)
    {
        return number*number*number;
    }
    public static void main(String[] args)
    {
        int number = 4;
        int result = cubeNumber(number);

        System.out.println(result);
    }

    
}
