package strings;
    // Problem : Valid Plaindrome
    // Approach 1 : Reverse String
    // Class Used : StringBuilder
    //Reason : String Builder provides reverse() method
    //easy to understand
    //Time Complexity:O(n)
    //Space Complexity:O(n)
public class IsPalindrome 
{
    public static void main(String[] args)
    {
        //Testcases: different input to test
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
        System.out.println("Input: " +input);
        System.out.println("Output:"+ result);

    }

    //write a logic for true
    public static boolean isPlanidrome(String input)
    {
        //Step : 1 -- convert everything to lowercase\
        //bcoz -- A and a should be treated as same
        input = input.toLowerCase();

        //Step : 2 -- keep only letters and digits
        //ignore : space, camma, full stop, colon etc
        String cleaned = "";

        for(int i = 0; i < input.length(); i++)
        {
            char currentCharacter = input.charAt(i);// currentchar = m
            if(Character.isLetterOrDigit(currentCharacter))// Character is inbuilt class
            {
                cleaned += currentCharacter;
            }
        }

        //Step : 3 -- reverse the cleaned String
        StringBuilder builder = new StringBuilder(cleaned);

        String reversed = builder.reverse().toString();

        //step : 4 -- compare
        return cleaned.equals(reversed);
    }
    
}
