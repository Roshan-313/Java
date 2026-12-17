package strings;

    //Problem : Decode compressed String
    //Input : a3b4c2
    //output : aaabbbbcc
    //Asssumption : every char is followed by single digit
    //Use String builder : Bcoz we don't know size of the output
    //Tc :
    //Sc :
public class DecodeCompString 
{
    public static void main(String[] args)
    {
        testdecode("a3b4c2");
        testdecode("x1y5");
        testdecode("m2n3");
        testdecode("a12");
        testdecode("3a2b1c");

    }
    
    //test method
    public static void testdecode(String input)
    {
        System.out.println("Input :"+input);
        System.out.println("Output :"+decode(input));
    }

    public static String decode(String input)
    {
        StringBuilder answer = new StringBuilder();

        for(int i = 0; i < input.length(); i = i + 2)
        {
            //Read Character
            char  currChar = input.charAt(i);
            //Read Digit
            int number = input.charAt(i+1) - '0';//parsing -- converting one char to other
            // number = '3' - '0' = 51 - 48 = 3;
           // number = number * 10 + (input.charAt(i) - '0'); --> any type input
            //append
            for(int count = 1; count <= number; count++)
            {
                answer.append(currChar);
            }
            
        }
        return  answer.toString();

    }
}
