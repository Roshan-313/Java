package JavaAssinmentQuestions.ForEach;

public class Searchobj 
{
    boolean search(int []arr , int key)
    {
        for(int x : arr)
        {
            if(x == key)
            {
                return true;
            }
        }
        return false;
    }
    public static void main(String[] args)
    {
        int arr[] = {10, 20, 30, 50};
        Searchobj obj = new Searchobj();
        boolean result1 = obj.search(arr,60);
        boolean result2 = obj.search(arr,30);
        System.out.println(result1);
        System.out.println(result2);
    }
    
}
