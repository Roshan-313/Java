package FunctionsDeclaration;

public class PrintArray 
{
    static void printLeftToRight(int[] arr)
    {
        for(int i = 0; i < arr.length; i++)
        {
            System.out.print(arr[i] + " --> ");
        }
    }

    static void printRightToLeft(int[] arr)
    {
        for(int i = arr.length-1 ; i >= 0; i--)
        {
            System.out.print(arr[i] + " --> ");
        }
    }
    
    
    static void printFromBothSides(int[] arr)
    {
        int left = 0;
        int right = arr.length-1;

        
        while(left <= right)
        {
            System.out.print(arr[left] + " --> " + arr[right] + " -->");
            //System.out.print(arr[right] );
            left++;
            right--;
            //System.out.println();
            
        }
    }
    static  void printFromCentre(int[] arr)
    {
        int mid = arr.length/2;
        int left = 0;
        int right = 0;
        if(arr.length % 2 == 0)
        {
            left = mid - 1;
            right = mid;
        }
        else
        {
            left = mid;
            right = mid;
        }
         
        while(left >= 0 && right < arr.length)
        {
            System.out.print(arr[left] + " --> " + arr[right] + " --> ");
            left--;
            right++;
        }
        
    }
    public static void main(String[] args)
    {
        int array[] = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        printLeftToRight(array);
        System.out.println();
        printRightToLeft(array);
        System.out.println();
        printFromBothSides(array);
        System.out.println();
        printFromCentre(array);
    }
    
}
