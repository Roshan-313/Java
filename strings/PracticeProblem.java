package strings;

public class PracticeProblem 
{
    public static void main(String[] args)
    {
        // extractUserNameAndDomain();
        // checkHexdicimalOrBinary();
        // isInDateFormat();
        // removeSpecialChar();
        // removeSpaces();
        // countWords();
        isPlanidrome();
    }
    
    //Extract UserName and Domain
    public static void extractUserNameAndDomain()
    {
        String s1 = "rr4501868@gmail.com";
        // for(int i = 0; i < s1.length();i++)
        // {
        //     if(s1.charAt(i) == '@')         
        //     {
        //         System.out.print("UserName:");
        //         for(int j = 0; j < i; j++)
        //         {
        //             System.out.print(s1.charAt(j));
        //         }
        //         System.out.println();
        //         System.out.print("Domain:");
        //         for(int k = i+1; k < s1.length();k++)
        //         {
        //             System.out.print(s1.charAt(k));
        //         }
        //     }

        // }

        int index = s1.indexOf('@');
        if(index != -1)
        {
            System.out.println("UserName : " + s1.substring(0,index));
            System.out.println("Domain : " + s1.substring(index+1));
        }
    }

    // Check whether the given String is Hexadecimal or Binary
    public static void checkHexdicimalOrBinary()
    {
        String s1 = "A0b2C4f";

        if(s1.matches("[A-fa-f0-9]+"))
        {
            System.out.println("Hexadecimal");
        }
        if(s1.matches("[01]*"))
        {
            System.out.println("Binary");
        }
    }

    //Check whether the given String is Date Format
    public static void isInDateFormat()
    {
        String s1 = "01/12/200";
        if(s1.matches("\\d{2}/\\d{2}/\\d{4}"))
        {
            System.out.println("Valid Format");
        }
        else
        {
            System.out.println("Invalid Format");
        }
    }

    //remove sprcial character 
    public static void removeSpecialChar()
    {
        String s1 = "Ro#s*han@123";
        //s1 = s1.replaceAll("\\W", "");
        s1 = s1.replaceAll("[^a-zA-Z0-9]", "");
        System.out.println(s1);

    }

    //remove spaces
    public static void removeSpaces()
    {
        String s1 = "Ros  H a n";
        //s1 = s1.replaceAll(" ", "");
        s1 = s1.replaceAll("\\W", "");
        System.out.println(s1);
    }

    // Count Words
    public static void countWords()
    {
        String s1 = "I Love Java";
        String[] words = s1.trim().split("\\s+");//\s+	Matches one or more space split()	Splits the string into words
        System.out.println("Words Count :" + words.length);

    }

    public static void isPlanidrome()
    {
        String s ="A man, a plan, a canal: Panama";
        if(s.length() == 0)
        {
            System.out.println("null");
        }
        String arr = s.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

        int left = arr.charAt(0);
        int right = arr.charAt(arr.length()-1);

        while(left < right)
        {
            if(left != right)
            {
                System.out.println("false");
            }
            left++;
            right--;
        }
        System.out.println("true");
    }

}
