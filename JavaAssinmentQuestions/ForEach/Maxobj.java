package JavaAssinmentQuestions.ForEach;

public class Maxobj 
{
    int max(int [] arr)
    {
        int max = arr[0];
        for(int x : arr)
        {
            if( x > max)
            {
                max = x;
            }
        }
        return max;
    }
    public static void main(String[] args)
    {
        int arr[] = {10, 20, 45, 6, 18};
        Maxobj obj = new Maxobj();
        int result = obj.max(arr);
        System.out.println(result);
    }
    
}
