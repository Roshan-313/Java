package Integer_Array_Practice_Q;

import java.util.Arrays;

public class EvenOddCount
{
    public int[] CountEvenAndOdd(int[] arr)
    {
        int odd = 0;
        int even = 0;

        if(arr == null || arr.length == 1)
        {
            return arr;
        }
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 != 0)
            {
                odd++;
            }
            else
            {
                even++;
            }
        }

        return new int[]{odd, even};
    }

    public static void main(String[] args)
    {
        int arr[] = {3, 8, 5, 2, 7};

        EvenOddCount obj = new EvenOddCount();

        int[] result = obj.CountEvenAndOdd(arr);

        System.out.println(Arrays.toString(result));
    }
}