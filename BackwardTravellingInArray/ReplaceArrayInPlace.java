package BackwardTravellingInArray;

public class ReplaceArrayInPlace 
{
    static int[] replaceArray(int [] arr)
    {
        int temp = 0;
        int i = 0; 
        int j = arr.length-1;
        while(i < j)
        {
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        return arr;
    }

    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4, 5};
        
        int[] result = replaceArray(arr);
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(result[i] + " ");
        }
    }
    
}
