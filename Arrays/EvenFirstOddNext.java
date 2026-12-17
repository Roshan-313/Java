
package Arrays;

public class EvenFirstOddNext
{
    public static void sortArray(int[] arr)
    {
        int temp = 0;
        int j = 0;

        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] % 2 == 0)
            {
                temp = arr[j];
                arr[j] = arr[i];
                arr[i] = temp;

                j++;
            }
        }
    }

    public static void printArray(int[] arr)
    {
        for(int x : arr)
        {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static void main(String[] args)
    {
        int arr[] = {3, 1, 2, 4};

        System.out.println("Array before Sorting:");
        printArray(arr);

        System.out.println("Array After Sorting:");
        sortArray(arr);
        printArray(arr);
    }
}

