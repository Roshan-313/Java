package JavaAssinmentQuestions.ForEach;

public class CountGivenNum 
{
    static int findNum(int []arr , int key)
    {
        int count = 0;
        for(int x : arr)
        {
            if(x == key)
            {
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4, 2, 5, 7, 2, 9};
        System.out.println(findNum(arr,2));
    }
    
}
