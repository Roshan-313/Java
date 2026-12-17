package Char_Array_Practice_Q;

public class CheckAtleast8CharAndOnedigit 
{
    public boolean toCheckCondition(char[] arr)
    {
        if(arr.length >= 8)
        {
            for(char ch : arr)
            {
                if(ch >= '1' && ch <= '9')
                {
                    return true;
                }
            }
        }
        return false;
    }
    public static void main(String[]args)
    {
        char[] arr = {'s','e','c','r','e','t','8','t'};
        CheckAtleast8CharAndOnedigit obj = new CheckAtleast8CharAndOnedigit();
        boolean result = obj.toCheckCondition(arr);
        System.out.println(result);
    }
    
}
