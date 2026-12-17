package Integer_Array_Practice_Q;

public class CountTemp 
{
    public int countTempDaybefore(int[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length-1; i++)
        {
            if(arr[i+1] > arr[i])
                {
                    count++;//4
                }
            
        }
        return count;
    }
    public static void main(String[] roshan)
    {
        int arr[] = {30, 32, 31, 35, 36, 34, 37};
        CountTemp obj = new CountTemp();
        int result = obj.countTempDaybefore(arr);
        System.out.println(result);
    }
    
}
