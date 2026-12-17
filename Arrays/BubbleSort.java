package Arrays;
public class BubbleSort 
{
    public static void bubbleSort(int [] arr)
    {
        //arr[] = {20,30,10,50,40}; new arr[] ={10,20,30,40,50}
        int temp = 0;

        if(arr == null || arr.length == 0)
        {
            return;
        }
        for(int i = 0; i < arr.length; i++)//how many loops has to run
        {
            for(int j = 0; j < arr.length-1; j++)//loop traverse//1
            {
                if(arr[j+1] < arr[j])//arr[4] = 40 < arr[3] = 50
                {
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
    }

    public static void printSortedArray(int [] arr)
    {
        for(int value : arr)
        {
            System.out.print(value + " ");
        }
        System.out.println();
    }
    public static void main(String[] args)
    {
       int arr [] = {5, 4, 3, 2, 1};
        // int arr [] = {};
        // int arr [] = null;

        System.out.println("Before Sorting : ");
        printSortedArray(arr);

        System.out.println("After Sorting : ");
        bubbleSort(arr);
        printSortedArray(arr);
    }

    
}
