package BackwardTravellingInArray;

public class FindFirstNegative 
{
    static int getFirstNegative(int[]arr)
    {
        for(int i = arr.length-1; i >= 0; i--)
        {
            if(arr[i] < 0)
            {
                return arr[i];
            }
        }
        return 0;
    }
    public static void main(String[] args)
    {
        int[] arr = {2,-3,4,5,-7,-10};
        System.out.println(getFirstNegative(arr));
    }
    
}
