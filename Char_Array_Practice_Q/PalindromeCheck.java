package Char_Array_Practice_Q;

public class PalindromeCheck 
{
    public boolean ispalindrome(char[] arr)
    {
        int left = 0;
        int right = arr.length-1;
        while (left < right) 
        {
            if(arr[left] != arr[right])
            {
                return false;
            }
            left++;
            right--;
        }
        return true;
        
    }
    public static void main(String[] args)
    {
        char[] arr = {'m','a','r','d','u','a','m'};
        PalindromeCheck obj = new PalindromeCheck();
        boolean result = obj.ispalindrome(arr);
        System.out.println(result);
    }
    
}
