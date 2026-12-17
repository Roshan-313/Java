package JavaAssinmentQuestions.Varargs;

public class CountKey 
{
    static void countkey(int... x)
    {
        int count = 0;

        for(int a : x)
        {
            if(a == 20)
            {
                count++;
            }
        }

        System.out.println(count);
    }

    public static void main(String[] args)
    {
        countkey(10, 20, 30, 20, 50, 20);
    }
}