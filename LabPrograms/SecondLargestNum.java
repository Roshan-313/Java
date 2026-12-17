package LabPrograms;

public class SecondLargestNum 
{
    static void printSecondLagrestNum(int [] a)
    {
        int largest = a[0];
        int secondlargest = 0;
        for(int x : a)
        {
            if(x > largest)
            {
                secondlargest = largest;
                largest = x;
            }
        }
        System.out.println("The Second Largest number in an array :" +secondlargest);
    }
    public static void main(String[] args)
    {
        //int arr[] = {12, 45, 7, 23, 48, 18};
        int arr[] = {10,10,10,10};
        printSecondLagrestNum(arr);
    }
    
}
