package JavaAssinmentQuestions.ForEach;

public class Max 
{
   static int findMax(int arr[])
        {
            int max = arr[0];
            for(int x : arr)
            {
               if(x > max)
               {
                    max = x;
               }
            }
            return max;
        // System.out.println("Maximum number is :" +max);
        }
    public static  void main(String[] args)
    {
        int arr[] = {2, 4, 6, 8};
        System.out.println(findMax(arr));
        
    }
}
