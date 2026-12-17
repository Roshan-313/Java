package Char_Array_Practice_Q;

import java.util.Arrays;

public class ReturnNewArray 
{
    public char[] returnFirstAndLastChar(char[] arr)
    {
        char[] result = new char[2];
        result[0] = arr[0];
        result[1] = arr[arr.length-1];
        return result;
    }
    public static void main(String[] args)
    {
        char[] arr = {'m','a','n','g','o'};
        ReturnNewArray obj = new ReturnNewArray();
        char[] result = obj.returnFirstAndLastChar(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
