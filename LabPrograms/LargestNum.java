package LabPrograms;

public class LargestNum 
{
    static void printLargestNum(int [] a)
    {
        int largest = a[0];
        for(int x : a)
        {
            if(x > largest)
            {
                largest = x;
            }
        }
        System.out.println("The Largest Element in an array :" +largest);
    }
    public static void main(String[] args)
    {
        int arr[] = {12, 5, 27, 8, 19};
        // int largest = arr[0];
        // for(int i = 0; i < arr.length; i++)
        // {
        //     if(arr[i] > largest)
        //     {
        //         largest = arr[i];
        //     }
        // }
        // System.out.println("The Largest element in an array :" +largest);
        printLargestNum(arr);
    }
    
}
