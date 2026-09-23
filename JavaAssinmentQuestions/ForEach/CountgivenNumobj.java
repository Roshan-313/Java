package JavaAssinmentQuestions.ForEach;

public class CountgivenNumobj 
{
    int countgivenNum(int []arr, int key)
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
        int arr[] = {10, 4, 5, 8, 4, 20, 4};
        CountgivenNumobj obj = new CountgivenNumobj();
        int result = obj.countgivenNum(arr,4);
        System.out.println(result);
    }
    
}
