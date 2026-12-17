package Integer_Array_Practice_Q;

public class DifferenceBtLargeAndSmallNum
{
    public int differenceBetweenNum(int [] arr)
    {
        int largest = arr[0];
        int smallest = arr[0];
        if(arr == null || arr.length == 1)
            {
                return -1;
            }
        for(int i = 1; i < arr.length; i++)
        {
            if(arr[i] > largest)
            {
                largest = arr[i];
            }
            if(arr[i] < smallest)
            {
                smallest = arr[i];
            }

        }
        return largest - smallest;
    }
    public static void main(String[] args)
    {
        int arr[] = {4, 10, 26, 1, 5};
        DifferenceBtLargeAndSmallNum obj = new DifferenceBtLargeAndSmallNum();
        int result = obj.differenceBetweenNum(arr);

        System.out.print(result);
    }
}
