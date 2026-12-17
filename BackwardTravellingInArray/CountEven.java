package BackwardTravellingInArray;
public class CountEven 
{
    static int getEvenCount(int[] arr)
    {
        if(arr == null)
        {
            return 0;
        }
        int count = 0;
        for(int i = arr.length-1; i >= 0; i--)
        {
            if(arr[i] % 2 == 0)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int arr[] = {2, 3, 5, 6, 8, 9, 0, -4};
       System.out.println(getEvenCount(arr));
    }

    
}