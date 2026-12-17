package Char_Array_Practice_Q;

import java.util.Arrays;

public class RemoveVowels 
{
    public  char[] removeVowels(char[] arr)
    {
        int j = 0;
        char[] result = new char[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];
            if(ch != 'a' && ch != 'e' && ch != 'i' && ch != 'o' && ch != 'u')
            {
                result[j] = ch;
                j++;
            }
        }

        char[] finalresult = new char[j];
        for(int i = 0; i < j; i++)
        {
            finalresult[i] = result[i];
        }
        return finalresult;  
    }
    public static void main(String[] args)
    {
        char[] arr = {'p','r','o','g','r','a','m'};
        RemoveVowels obj = new RemoveVowels();
        char[] result = obj.removeVowels(arr);
        System.out.println(Arrays.toString(result));

    }
    
}
