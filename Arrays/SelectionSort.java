package Arrays;

public class SelectionSort 
{
    public static void selectionSort(int[] arr)
    {
        int minIndex;
        int temp ;
        for(int i = 0; i < arr.length; i++)
        {
            minIndex = i;
            for(int j = i+1; j < arr.length; j++)
            {
                if(arr[j] < arr[minIndex])
                {
                    minIndex = j;//2,
                }
            }
            temp = arr[i];
            arr[i] = arr[minIndex];
            arr[minIndex] = temp;
        }
    }

    public static void printSortedArray(int []arr)
    {
        for(int x : arr)
        {
            System.out.print(x + " ");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
        int arr[] = {9, 2, 6, 16, 13};
        selectionSort(arr);
        printSortedArray(arr);
    }
    
}
