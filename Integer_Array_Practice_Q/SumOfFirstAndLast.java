package Integer_Array_Practice_Q;

public class SumOfFirstAndLast 
{
    public int sumofFirstandLastNum(int[] arr)
    {
        int sum = 0;
        sum = arr[0] + arr[arr.length-1];
        return sum;
    }
    public static void main(String[] args)
    {
        int arr[] = {7, 3, 9, 10};
        SumOfFirstAndLast obj = new SumOfFirstAndLast();
        int result = obj.sumofFirstandLastNum(arr);
        System.out.println(result);
    }
    
}
