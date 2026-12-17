package Arrays;

public class InsertionSort 
{
    public static void insertinSort(int[] arr)
    {
        if(arr == null || arr.length == 0)
        {
            return ;
        }
        for(int i = 1; i < arr.length; i++)
        {
            int key = arr[i];
            int j = i - 1;
            while(j >= 0 && key < arr[j])
            {
                arr[j+1] = arr[j];
                j--; 
            }
            arr[j+1] = key;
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
        int arr[] = {8,7,6,5,4};
        insertinSort(arr);
        printSortedArray(arr);
    }
    
}
