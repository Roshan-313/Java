package LabPrograms;

public class SearchElement 
{
    // static void searchelement(int [] a, int key)
    // {
    //     for(int x : a)
    //     {
    //         if(x == key)
    //         {
    //             System.out.println();
    //         }
    //     }
    // }
    public static void main(String[] args)
    {
        int arr[] = {10, 20, 30, 40, 50};
        //searchelement(arr,20);
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == 30)
            {
                System.out.println(i);
            }
        }
    }
    
}
