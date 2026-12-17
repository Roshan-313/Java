package Char_Array_Practice_Q;

import java.util.Arrays;

public class CountCharInArray 
{
    public int[] getCharCountInArr(char[] arr)
    {
        int redCount = 0;
        int greenCount = 0;
        int yellowCount = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 'R')
            {
                redCount++;
            }
            if(arr[i] == 'G')
            {
                greenCount++;
            }
            if(arr[i] == 'Y')
            {
                yellowCount++;
            }
        }
        return new int[] {redCount,greenCount,yellowCount};
    }
    public static void main(String[] args)
    {
        char [] arr = {'R','G','G','Y','R','G'};
        CountCharInArray obj = new CountCharInArray();
        int[] result = obj.getCharCountInArr(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
