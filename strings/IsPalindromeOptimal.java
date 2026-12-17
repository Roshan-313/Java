package strings;

    //Approach : best approach using string and two pointers
    //Reason : only traversal is requried , no extra objects
public class IsPalindromeOptimal 
{
    public static void main(String[] args)
    {
        testPalindrome("madam");
        testPalindrome("rerecar");
        testPalindrome("hello");
        testPalindrome("A man,a plan, a canal: Panama");
        testPalindrome("race a car");
        testPalindrome("112211");
        testPalindrome("a2c2a");
        testPalindrome("");
    }

    public static void testPalindrome(String input)
    {
        boolean result = isPlanidrome(input);

        System.out.println("Input :" +input);
        System.out.println("Output :" +result);
    }
    
    public static boolean isPlanidrome(String input)
    {
        input = input.toLowerCase();
        boolean result = true;
        int left = 0;
        int right = input.length() - 1;

        while (left < right) 
        {
    
            // if(Character.isLetterOrDigit(input.charAt(left)) && Character.isLetterOrDigit(input.charAt(right)))
            // {
            //     if(input.charAt(left) != input.charAt(right))
            //     {
            //         return false;
            //     }
            // }
            // left++;
            // right--;

            //ignore non letters from left
            while(left < right && !Character.isLetterOrDigit(input.charAt(left)))
            {
                left++;
            }

            //ignore non letters from right
            while(left < right && !Character.isLetterOrDigit(input.charAt(right)))
            {
                right--;
            }
            
            if(input.charAt(left) != input.charAt(right))
            {
                return false;
            }
            left++;
            right--;
        }
        return result;
    }
}
