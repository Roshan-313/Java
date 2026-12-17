package Arrays;

public class QuickSort 
{
    static void quickSort(int[] arr, int low, int high)
    {
        if(low >= high)
        {
            return;
        }
        int pivot = arr[low];
        int i = low;
        int j = high;
        while(i <= j)
        {
            while( i <= high && arr[i] <= pivot)
            {
                i++;
            }
            while(j > low && arr[j] > pivot)
            {
                j--;
            }

            if(i < j)
            {
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp; 
            }

        }
        int temp = arr[low];
        arr[low] = arr[j];
        arr[j] = temp;

        quickSort(arr,low,j-1);
        quickSort(arr,j+1,high);

    }

    static void printArray(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
       // int arr[] = {50,15,80,25,60,10,90,40,70,30};
        int arr[] = {8,3,1,5,4,2};
        System.out.println("Before Sorting");
        printArray(arr);
        quickSort(arr, 0,arr.length-1);
        System.out.println("After Sorting");
        printArray(arr);

    }
    
}
