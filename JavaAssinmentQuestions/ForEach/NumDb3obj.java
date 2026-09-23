package JavaAssinmentQuestions.ForEach;

public class NumDb3obj 
{
    int numDivisible3(int [] arr)
    {
        int count = 0;
        for(int x : arr)
        {
            if(x % 3 == 0)
            {
                count++;
            }
        }
        return count++;
    }
    public static void main(String[] args)
    {
        int arr[] = {2, 3, 6, 8, 9, 20, 27};
        NumDb3obj obj = new NumDb3obj();
        int result = obj.numDivisible3(arr);
        System.out.println(result);
    }
    
}
