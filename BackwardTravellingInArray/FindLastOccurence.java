package BackwardTravellingInArray;

public class FindLastOccurence 
{
    static int findLastOccurence(int [] arr , int target)
    {
        for(int i = arr.length-1; i >=0; i--)
        {
            if(arr[i] == target)
            {
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args)
    {
        int arr [] = {-2, 5,9,8,-6, 8, 5, -10};
        int target = 8;
        System.out.println(findLastOccurence(arr,target));

    }
    
}
