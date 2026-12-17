package Char_Array_Practice_Q;

public class CheckCondition 
{
    public boolean checkAtleastOneDigit(char[] arr)
    {
        for(char x : arr)
        {
            if(x >= '1' && x <= '9')
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args)
    {
        char[] arr = {'p','a','s','s','2'};
        CheckCondition obj = new CheckCondition();
        boolean result = obj.checkAtleastOneDigit(arr);
        System.out.println(result);
    }
    
}
