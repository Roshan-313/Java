package Arrays;

public class Duplicates 
{
    public static void main(String [] args)
    {
        int[] arr = {3,1,5,0,3,1};
        // printDuplicates(arr);
        // printDuplicates1(arr);
        printDuplicatesAdvance(arr);
    }

    static void printDuplicates(int[] arr)
    {
        int[] arr1 = new int[arr.length+1];
        for(int i = 0; i < arr.length; i++)
        {
            arr1[arr[i]]++;
        }

        for(int i = 0; i < arr1.length; i++)
        {
            if(arr1[i] > 1)
            {
                System.out.print(i + " ");
            }
        }

    }

    static void printDuplicates1(int[] arr)
    {
        boolean[] isDuplicate = new boolean[arr.length+1];
        for(int i = 0; i < arr.length; i++)
        {
            //if it is already true means before you already visited
            if(isDuplicate[arr[i]] == true)
            {
                System.out.println("Duplicate element is found " +arr[i]);
            }
            else
            {
                isDuplicate[arr[i]] = true;
            }
        }

    }

    static void printDuplicatesAdvance(int[]arr)
    {
        
        // for(int i = 0; i < arr.length; i++)
        // {
        //     int value = Math.abs(arr[i]);
        //     if(arr[value] < 0)
        //     {
        //         int duplicate = Math.abs(arr[i]);
        //         System.out.println(duplicate);
        //     }
        //     else
        //     {
        //         arr[value] = arr[value] * (-1);
        //     }

        // }

        //without using Math.abs
        // for(int i = 0; i < arr.length; i++)
        // {
        //     int value = arr[i];
        //     if(value < 0)
        //     {
        //         value = value * (-1);
        //     }
        //     if(value == 0)
        //     {
        //         continue;
        //     }
        //     int index = value - 1;
        //     if(arr[index] < 0)
        //     {
        //         System.out.print(value + " ");
        //     }
        //     else
        //     {
        //         arr[index] = arr[index] * (-1);
        //     }
        // }


        //optimized code to find duplicates in an array
        int n = arr.length;
        for(int i = 0; i < arr.length; i++)
        {
            
            int value = arr[i] % n;
            if(arr[value] >= n)
            {
                System.out.print(value + " ");
            }
            else
            {
                arr[value] = arr[value] + n;
            }
        }
        
    }
    
}