package Arrays;

public class MoveZerosToEnd 
{
    static int[] moveZerosToEnd(int[] arr)
    {
        int temp = 0;
        int j = 0;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] != 0)
            {
                temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
                j++;
            }
        }
        return arr;

    }
    public static void main(String[] args)
    {
        int[] arr = {0, 1, 0, 2, 3, 0, 5};
        int[] result = moveZerosToEnd(arr);
        for(int i = 0; i < result.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
