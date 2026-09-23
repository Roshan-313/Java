package PassByValue;

public class Sum 
{
    static int sumNumber(int x , int y)
    {
        return  x + y;
    }
    public static  void main(String [] args)
    {
        int a = 10 , b = 30;
        int result =  sumNumber(a , b);

        System.out.println(result);
    }
    
}
