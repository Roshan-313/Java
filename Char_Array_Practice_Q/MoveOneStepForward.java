package Char_Array_Practice_Q;

import java.util.Arrays;

public class MoveOneStepForward 
{
    public char[] moveOneStepForward(char[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'z')
            {
                arr[i] = 'a';
            }
            else
            {
                arr[i] = (char)(arr[i] + 1);
            }
        }
        return arr;
    }
    public static void main(String[] args)
    {
        char[] arr = {'c','a','t','z'};
        MoveOneStepForward obj = new MoveOneStepForward();
        char[] result = obj.moveOneStepForward(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
