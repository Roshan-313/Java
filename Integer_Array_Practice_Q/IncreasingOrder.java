package Integer_Array_Practice_Q;


public class IncreasingOrder 
{
    public boolean isIncreasingOrder(int [] arr)
    {
        for(int i = 0; i < arr.length - 1; i++)
        {
            if(arr[i+1] <= arr[i])
            {
                return false;
            }
        }
        return true;
    }
    public static void main(String[] args)
    {
        int arr[] = {2, 5, 9, 14};
        IncreasingOrder obj = new IncreasingOrder();
        boolean result = obj.isIncreasingOrder(arr);
        System.out.println(result);
    }
    
}
