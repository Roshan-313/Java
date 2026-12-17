package Integer_Array_Practice_Q;

import java.util.Arrays;

public class DoubleOddAndHalfEven
{
    public int[] doubleOddAndHalfEven(int[] arr)
    {
        int [] result = new int[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                result[i] = arr[i]/2;
            }
            else
            {
               result[i] = arr[i] * 2;
            }
        }
        
        // int j = 0;
        
        // for(int i = 0; i < arr.length; i++)
        // {
        //     result[j] = arr[i];
        //     j++;
        // }
        return result;
    }

    public static void main(String[] args)
    {
        int arr[] = {4, 7, 10, 3};
        DoubleOddAndHalfEven obj = new DoubleOddAndHalfEven();
        int [] result = obj.doubleOddAndHalfEven(arr);
        System.out.println(Arrays.toString(result));
    }
    
}
