package BackwardTravellingInArray;

public class PrintElementsGreaterThanNum 
{
    static int[] printNumGreaterThanNum(int[] arr, int num)
    {
        int count = 0;
        for(int i = arr.length-1; i >= 0; i--)
        {
            if(arr[i] > num)
            {
                count++;
            }
        }
        int [] result = new int[count];
        int j = 0;
        for(int i = arr.length-1; i >= 0; i--)
        {
            if(arr[i] > num)
            {
                result[j] = arr[i];
                j++;
            }
        }
        return result;
    }
    public static void main(String[] args)
    {
        int arr[] = {12,3,7,8,10,5};
        int num = 5;
        int[] result = printNumGreaterThanNum(arr, num);

        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
