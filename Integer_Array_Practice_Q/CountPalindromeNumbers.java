package Integer_Array_Practice_Q;

public class CountPalindromeNumbers 
{
    
public int countPalindromeNum(int[] arr)
{
    int digit = 0;
    int count = 0;

    for (int i = 0; i < arr.length; i++)
    {
        int num = arr[i];
        int reverse = 0;

        while (num > 0)
        {
            digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }

        if (reverse == arr[i])
        {
            count++;
        }
    }

    return count;
}
    public static void main(String[] args)
    {
        int arr[] = {121, 45, 7, 1331, 80};
        CountPalindromeNumbers obj = new CountPalindromeNumbers();
        int result = obj.countPalindromeNum(arr);
        System.out.println(result);
    }
    
}
