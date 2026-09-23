package JavaAssinmentQuestions.ForEach;

public class DifferentNum 
{
    static void differentNum(int[] arr)
    {
        int positiveCount = 0;
        int zeroCount = 0;
        int negativeCount = 0;

        for(int x : arr)
        {
            if(x > 0)
            {
                positiveCount++;
            }
            else if(x == 0)
            {
                zeroCount++;
            }
            else
            {
                negativeCount++;
            }
        }
        System.out.println("Positive = " + positiveCount);
        System.out.println("Zero = " + zeroCount);
        System.out.println("Negative = " + negativeCount);
    }
    public static void main(String[] args)
    {
        int arr[] = {10, 20, -3, 0,-5,19,0};
        differentNum(arr);
    }
    
}
