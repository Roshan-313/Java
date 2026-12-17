package BackwardTravellingInArray;

public class MoveZerosToFront 
{
    static int[] moveZerosToFront(int[] arr)
    {
        int j = arr.length - 1;
        for(int i = arr.length - 1; i >= 0; i--)
        {
            if(arr[i] != 0)
            {
                arr[j] = arr[i];
                j--;
            }
        }
        while(j >= 0)
        {
            arr[j] = 0;
            j--;
        }
        return arr;
    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4, 0, 0};
        int[] result = moveZerosToFront(arr);
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }

    
}
