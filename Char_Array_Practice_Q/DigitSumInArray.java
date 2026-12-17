package Char_Array_Practice_Q;
public class DigitSumInArray 
{
    public int getDigitSumInArr(char[] arr)
    {
        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];
            if(ch >= '0' && ch <= '9')
            {
                sum = sum + (ch - '0');
            }
        }
        return sum;
    }
    public static void main(String[] args)
    {
        char[] arr = {'a','3','b','7','2'};
        DigitSumInArray obj = new DigitSumInArray();
        int result = obj.getDigitSumInArr(arr);
        System.out.println(result);
    }

    
}