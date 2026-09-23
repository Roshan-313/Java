package JavaAssinmentQuestions.ForEach;

public class Avg 
{
    static int avgNum(int []arr)
    {
        int avg = 0;
        int sum = 0;
        for(int x : arr)
        {
            sum = sum + x;
            avg = sum / arr.length;//15/5=3
        }
        return avg;
    }
    public static void main(String[] args)
    {
        int arr[] = {1, 2, 3, 4, 5};
        System.out.println(avgNum(arr));
    }
    
}
