package PassByValue;

public class Number 
{
    static  int getNumber(int num)
    {
        return num = 30;
    }
    public  static  void  main(String[] args)
    {
        int num  = 10;
        int result = getNumber(num);

        System.out.println(result);
    }
    
}
