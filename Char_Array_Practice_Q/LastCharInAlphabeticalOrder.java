package Char_Array_Practice_Q;

public class LastCharInAlphabeticalOrder 
{
    public char returnLastChar(char[] arr)
    {
        char max = arr[0];
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > max)
            {
                max = arr[i];
            }
        }
        return max;
    }
    public static void main(String[] args)
    {
        char [] arr = {'d','o','g','s'};
        LastCharInAlphabeticalOrder obj = new LastCharInAlphabeticalOrder();
        char result = obj.returnLastChar(arr);
        System.out.println(result);
    }
    
}
