package JavaAssinmentQuestions.ForEach;

public class Sumobj 
{
    int sum(int []arr)
    {
        int sum = 0;
        for(int x : arr)
        {
            sum = sum + x;
        }
        return sum;
    }
    public static void main(String[] args)
    {
        int arr[] = {10,20,30,40,50};
        Sumobj obj = new Sumobj();
        int result = obj.sum(arr);
        System.out.println("Sum = " +result);
    }
    
}
