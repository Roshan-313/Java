package Integer_Array_Practice_Q;

import java.util.Arrays;

public class ReplaceNegativeWithZero 
{
    public int[] replaceNegativeWithZero(int[]arr)
    {
        int [] result = new int[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] < 0)
            {
                result[i] = 0;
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
        int arr[] = {5, -3, 8, -1, 0};
        ReplaceNegativeWithZero obj = new ReplaceNegativeWithZero();
        int [] result = obj.replaceNegativeWithZero(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
