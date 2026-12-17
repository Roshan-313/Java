package Arrays;

public class LinearSearch 
{
    public static void linearSearch(int [] arr, int key)
    {
        boolean found = false;
        for(int i = 0; i < arr.length; i++)
        {
            if(arr[i] == key)
            {
                System.out.println("Key found at index : "+i);
                found = true;
                break;
            }
        }
        if(found == false)
        {
            System.out.println("Key not found");
        }
        
    }
    public static void main(String[] args)
    {
        int [] arr = {10, 20, 30, 40, 50};
        int key = 40;


        linearSearch(arr,key);
    }
    
}
