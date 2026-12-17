package Integer_Array_Practice_Q;

public class SumOfPositionNum 
{
    public int sumOfNumAtPositiongiven(int[] arr)
    {
       int sum = 0;
       for(int i = 0; i < arr.length; i = i + 2)
       {
            sum = sum + arr[i];
       }
       return sum;
    
        
    }
    public static void main(String[] args)
    {
        int arr[] = {10, 3, 20, 7, 30};
        SumOfPositionNum obj = new SumOfPositionNum();
        int result = obj.sumOfNumAtPositiongiven(arr);
        System.out.println(result);
    }
    
}
