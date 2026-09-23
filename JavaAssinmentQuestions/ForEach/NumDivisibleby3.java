package JavaAssinmentQuestions.ForEach;

public class NumDivisibleby3 
{
    static void numDivisible(int [] arr)
    {
        for(int x : arr)
        {
            if(x % 3 == 0)
            {
                System.out.println(x);
            }
        }
    }
    public static void main(String[] args)
    {
        int arr[] = { 3, 5, 6, 9, 12, 17, 18, 25, 30,60};
        numDivisible(arr);
    }
    
}
