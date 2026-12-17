package Integer_Array_Practice_Q;

public class MostRunsInAnOver 
{
    public int getMostRunsInAnOver(int [] arr)
    {
        int maxRunsInOver = 0;
        for(int i = 0; i < arr.length-1; i++)
        {
            if(arr[i] > arr[i+1])
            {
                maxRunsInOver = i;
            }
        }
        return maxRunsInOver+1;
    }
    public static void main(String[] args)
    {
        int arr[] = {6, 12, 4, 15, 9};
        MostRunsInAnOver obj = new MostRunsInAnOver();
        int result = obj.getMostRunsInAnOver(arr);
        System.out.println(result);

    }
    
}
