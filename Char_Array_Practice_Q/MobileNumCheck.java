package Char_Array_Practice_Q;

public class MobileNumCheck 
{
    public boolean checkMobileNum(char[] arr)
    {
        if(arr.length == 10)
        {
            for(int i = 0; i < arr.length; i++)
            {
                if(arr[i] < '0' || arr[i] > '9')
                {
                    return false;
                }
            }
            return true;
        }
        return false;
    }
    public static void main(String[] args)
    {
        char[] arr = {'9','8','4','3','0','2','3','4','5','6'};
        MobileNumCheck obj = new MobileNumCheck();
        boolean result = obj.checkMobileNum(arr);
        System.out.println(result);
    }
    
}
