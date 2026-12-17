package LabPrograms;

public class SmallestNum 
{
    static void printSmallNum(int[] a)
    {
        int snum = a[0];
        for(int x : a)
        {
            if(x < snum)
            {
                snum = x;
            }
        }
        System.out.println("The smallest element in an array :" +snum);
    }
    public static void main(String[] args)
    {
        int arr[] = {15, 7, 23, 4, 18};
        printSmallNum(arr);
        // int snum = arr[0];
        // for(int i = 0; i < arr.length; i++)
        // {
        //     if(arr[i] < snum)
        //     {
        //         snum = arr[i];
        //     }
        // }
        // System.out.println("The Smallest number in an array :" +snum);
    }
    
}
