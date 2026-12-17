package Integer_Array_Practice_Q;

import java.util.Arrays;

public class SumOfItsDigits 
{
    public int[] sumOfItsDigits(int[] arr)
    {
        int num = 0;
        int sum = 0;
        int [] result = new int[arr.length];
        for(int i = 0; i < arr.length; i++)
        {
            num = arr[i];
            sum = 0;

            
            int digit = 0;
            while (num > 0) 
            {
                digit = num % 10;
                sum = sum + digit;
                num = num / 10;
            }
            result[i] = sum;

        }
        return result;

        

    }
    public static void main(String[] args)
    {
        int arr[] = {123, 45, 9};
        SumOfItsDigits obj = new SumOfItsDigits();
        int [] result = obj.sumOfItsDigits(arr);
        System.out.println(Arrays.toString(result));


    }
    
}
