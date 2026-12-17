package Char_Array_Practice_Q;

import java.util.Arrays;

public class ReplaceSpaceByUnderScore 
{
    public char[] replaceSpaceByUnderScore(char[] arr)
    {
        char[] result = new char[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            char ch = arr[i];
            if(ch == ' ')
            {
                ch = '_';
            }
            result[i] = ch;
        }
        return result;
    }
    public static void main(String[] args)
    {
        char[] arr = {'h','i',' ','t','h','e','r','e'};
        ReplaceSpaceByUnderScore obj = new ReplaceSpaceByUnderScore();
        char[] result = obj.replaceSpaceByUnderScore(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
