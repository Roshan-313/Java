package Integer_Array_Practice_Q;

import java.util.Arrays;

public class DailyStepCount 
{
    public int[] countActiveDaysAndBestSteps(int[] arr)
    {
        int bestStep = arr[0];
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] >= 10000)
            {
                count++;
            }
            if(arr[i] > bestStep)
            {
                bestStep = arr[i];
            }
        }
        return new int[] {count,bestStep};
    }
    public static void main(String[] args)
    {
        int arr[] = {8000, 12000, 10500, 9000, 15000};
        DailyStepCount obj = new DailyStepCount();
        int [] result = obj.countActiveDaysAndBestSteps(arr);
        System.out.println(Arrays.toString(result));

    }
    
}
