package Regex;

public class Regex 
{
    public static void main(String[] args)
    {
        //regex dot
        // do not matches any character new line
        String text = "a"; 
        System.out.println(text.matches(".")); // Any Character  

        //[abc]
        System.out.println(text.matches("[abc]"));

        //[abc][vz]
        System.out.println(text.matches("[abc][vz]"));

        //[^abc]
        System.out.println(text.matches("[^abc]"));

        //[a-z1-7]
        System.out.println(text.matches("[a-z1-7]"));

        //A/B
        System.out.println(text.matches("[A|B]"));

        //XZ -- exact sequece match 
        System.out.println(text.matches("[XZ]"));




    }
    
}
