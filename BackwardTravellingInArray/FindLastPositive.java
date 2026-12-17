package BackwardTravellingInArray;

public class FindLastPositive 
{
    static int getLastPositive(int []arr)
    {
        for(int i = arr.length-1; i >= 0; i--)
        {
            if(arr[i] > 0)
            {
                return arr[i];
            }
        }
        return -1;
    }
    public static void main(String[] args)
    {
        int[] arr = {-2, 9, -6, 8, 5, -10};
        System.out.println(getLastPositive(arr));
    }
    
}
