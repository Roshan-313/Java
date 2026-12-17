package Char_Array_Practice_Q;

import java.util.Arrays;

public class ConvertionOfChar 
{
    public char[] convertingChar(char[] arr)
    {
        char[] result = new char[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            //char ch = arr[i];
            if(arr[i] >= 'a' && arr[i] <= 'z')
            {
                result[i] = (char)(arr[i]-32);
            }
            else
            {
                result[i] = arr[i];
            }
        }
        return result;

    }
    public static void main(String[] args)
    {
        char []  arr = {'c','o','d','e','5'};
        ConvertionOfChar obj = new ConvertionOfChar();
        char[] result = obj.convertingChar(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
