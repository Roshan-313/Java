package JavaAssinmentQuestions.ForEach;

public class Sum 
{
    static int FindSum(int arr[])
        {
            int sum = 0;
            for(int x : arr)
            {
                sum = sum + x;
            }
             return sum;
        }
    public static  void main(String[] args)
    {
        int arr[] = {2, 4, 6, 8};
        System.out.println(FindSum(arr));
    }
    
}
