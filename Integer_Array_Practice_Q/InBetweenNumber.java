package Integer_Array_Practice_Q;

import java.util.Arrays;

public class InBetweenNumber 
{
    public int[] inBetweenNumber(int []arr)
    {
            if(arr == null || arr.length == 0)
            {
                return null;
            }
            int count = 0;
            for(int i = 0; i < arr.length; i++)
            {
                if(arr[i] > 50 && arr[i] < 100)
                {
                    count++;
                }
            }


            int [] result = new int[count];
            int j = 0;
            for(int i = 0; i < arr.length; i++)
            {
            if(arr[i] > 50 && arr[i] < 100)
            {
                result[j] = arr[i];
                j++;
            }
        }
        return result;
    }
    public static void main(String[] args)
    {
        InBetweenNumber obj = new InBetweenNumber();
        int[] arr = {45, 67, 100, 52, 99, 120, 50};
        int[] result = obj.inBetweenNumber(arr);
        // for(int i = 0; i  < result.length; i++)
        // {
        //     System.out.print(result[i] + " ");
        // }

        System.out.println(Arrays.toString(result));
    }
    
}
