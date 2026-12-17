package strings;

    //Approach 2 : valid clean String using String builder
    //Reason : Avoid creating multiple objects while cleaning
    //Tc:O(n)
    //Sc:
public class IsPlaindromeOptimize 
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
        //convert to lowercase
        input = input.toLowerCase();

        //use String builder as it has append() method to avooid creating new sting to get
        StringBuilder cleaned = new StringBuilder();
        for(int i = 0; i < input.length(); i++)
        {
            char currChar = input.charAt(i);

            if(Character.isLetterOrDigit(currChar))
            {
                cleaned.append(currChar);
            }
        }
        StringBuilder reverse = new StringBuilder(cleaned);
        reverse.reverse();// cleaned is reversed here

        //step : 4 -- compare
        return cleaned.toString().equals(reverse.toString());
    }

    
}
