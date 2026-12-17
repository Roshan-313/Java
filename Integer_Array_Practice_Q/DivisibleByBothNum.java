package Integer_Array_Practice_Q;

public class DivisibleByBothNum 
{
    public int isDivibleBy3And5(int[] arr)
    {
        int count = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 3 == 0 && arr[i] % 5 == 0)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int arr[] = {15, 9, 30, 10, 45, 7};
        DivisibleByBothNum obj = new DivisibleByBothNum();
        int result = obj.isDivibleBy3And5(arr);
        System.out.println(result);
    }
    
}
