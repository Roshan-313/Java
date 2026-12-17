package Char_Array_Practice_Q;

import java.util.Arrays;

public class PositionOfAnGivenChar 
{
    public int[] getPositionsOfGivenChar(char[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'l')
            {
                count++;
            }
        }
        int j = 0;
        int[] index = new int[count];
        for(int i = 0 ; i < arr.length; i++)
        {
            if(arr[i] == 'l')
            {
                index[j] = i;
                j++;
            }
        }
        return index;
    }
    public static void main(String[] args)
    {
        char[] arr = {'h','e','l','l','o'};
        PositionOfAnGivenChar obj = new PositionOfAnGivenChar();
        int[] result = obj.getPositionsOfGivenChar(arr);
        System.out.println(Arrays.toString(result));
    }
    
}


